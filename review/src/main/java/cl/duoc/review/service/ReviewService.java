package cl.duoc.review.service;

import cl.duoc.review.dto.ReviewRequestDTO;
import cl.duoc.review.dto.ReviewResponseDTO;
import cl.duoc.review.model.Review;
import cl.duoc.review.model.User;
import cl.duoc.review.model.Destination;
import cl.duoc.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewService {
    
    private final ReviewRepository reviewRepository;
    private final DestinationServiceClient destinationServiceClient;
    
    @Transactional
    public ReviewResponseDTO createReview(ReviewRequestDTO request, User user) {
        log.info("Creating review for user {} and destination {}", user.getId(), request.getDestinationId());
        
        // Validate destination exists
        Destination destination = destinationServiceClient.getDestinationById(request.getDestinationId());
        
        // Create review
        Review review = new Review();
        review.setUserId(user.getId());
        review.setDestinationId(request.getDestinationId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        
        Review savedReview = reviewRepository.save(review);
        log.info("Review created with ID: {}", savedReview.getId());
        
        return mapToResponse(savedReview, user, destination);
    }
    
    public List<ReviewResponseDTO> getReviewsByDestination(Long destinationId) {
        log.info("Fetching reviews for destination: {}", destinationId);
        
        // Verify destination exists
        destinationServiceClient.getDestinationById(destinationId);
        
        List<Review> reviews = reviewRepository.findByDestinationId(destinationId);
        return reviews.stream()
                .map(this::mapToResponseWithoutUser)
                .collect(Collectors.toList());
    }
    
    public List<ReviewResponseDTO> getReviewsByUser(Long userId) {
        log.info("Fetching reviews for user: {}", userId);
        
        List<Review> reviews = reviewRepository.findByUserId(userId);
        return reviews.stream()
                .map(this::mapToResponseWithoutDestination)
                .collect(Collectors.toList());
    }
    
    public ReviewResponseDTO getReviewById(Long id) {
        log.info("Fetching review by ID: {}", id);
        
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with ID: " + id));
        
        return mapToResponseWithoutUser(review);
    }
    
    @Transactional
    public ReviewResponseDTO updateReview(Long id, ReviewRequestDTO request, User user) {
        log.info("Updating review {} for user {}", id, user.getId());
        
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with ID: " + id));
        
        // Verify ownership
        if (!review.getUserId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to update this review");
        }
        
        // Verify destination exists
        Destination destination = destinationServiceClient.getDestinationById(request.getDestinationId());
        
        review.setDestinationId(request.getDestinationId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        
        Review updatedReview = reviewRepository.save(review);
        log.info("Review updated with ID: {}", updatedReview.getId());
        
        return mapToResponse(updatedReview, user, destination);
    }
    
    @Transactional
    public void deleteReview(Long id, User user) {
        log.info("Deleting review {} for user {}", id, user.getId());
        
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with ID: " + id));
        
        // Verify ownership
        if (!review.getUserId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to delete this review");
        }
        
        reviewRepository.delete(review);
        log.info("Review deleted with ID: {}", id);
    }
    
    private ReviewResponseDTO mapToResponse(Review review, User user, Destination destination) {
        return ReviewResponseDTO.builder()
                .id(review.getId())
                .userId(review.getUserId())
                .username(user != null ? user.getUsername() : "Unknown")
                .destinationId(review.getDestinationId())
                .destinationName(destination != null ? destination.getName() : "Unknown")
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
    
    private ReviewResponseDTO mapToResponseWithoutUser(Review review) {
        return ReviewResponseDTO.builder()
                .id(review.getId())
                .userId(review.getUserId())
                .destinationId(review.getDestinationId())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
    
    private ReviewResponseDTO mapToResponseWithoutDestination(Review review) {
        return ReviewResponseDTO.builder()
                .id(review.getId())
                .userId(review.getUserId())
                .destinationId(review.getDestinationId())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}