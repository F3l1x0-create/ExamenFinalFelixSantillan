package cl.duoc.review.Controller;

import cl.duoc.review.dto.ApiResponse;
import cl.duoc.review.dto.ReviewRequestDTO;
import cl.duoc.review.dto.ReviewResponseDTO;
import cl.duoc.review.model.User;
import cl.duoc.review.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Review Management", description = "Endpoints for managing reviews")
public class ReviewController {
    
    private final ReviewService reviewService;
    
    @PostMapping
    @Operation(summary = "Create a new review")
    public ResponseEntity<ApiResponse<ReviewResponseDTO>> createReview(
            @Valid @RequestBody ReviewRequestDTO request,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            HttpServletRequest servletRequest) {
        
        log.info("Creating new review for destination: {}", request.getDestinationId());
        
        User user = new User();
        user.setId(1L);
        user.setUsername("usuario_prueba");
        user.setEmail("prueba@duoc.cl");
        
        ReviewResponseDTO response = reviewService.createReview(request, user);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Review created successfully", response, servletRequest.getRequestURI()));
    }
    
    @GetMapping("/destination/{destinationId}")
    @Operation(summary = "Get all reviews for a destination")
    public ResponseEntity<ApiResponse<List<ReviewResponseDTO>>> getReviewsByDestination(
            @PathVariable Long destinationId,
            HttpServletRequest servletRequest) {
        
        log.info("Fetching reviews for destination: {}", destinationId);
        
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByDestination(destinationId);
        
        return ResponseEntity.ok(
                ApiResponse.success("Reviews retrieved successfully", reviews, servletRequest.getRequestURI())
        );
    }
    
    @GetMapping("/user/{userId}")
    @Operation(summary = "Get all reviews by a user")
    public ResponseEntity<ApiResponse<List<ReviewResponseDTO>>> getReviewsByUser(
            @PathVariable Long userId,
            HttpServletRequest servletRequest) {
        
        log.info("Fetching reviews for user: {}", userId);
        
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByUser(userId);
        
        return ResponseEntity.ok(
                ApiResponse.success("Reviews retrieved successfully", reviews, servletRequest.getRequestURI())
        );
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get review by ID")
    public ResponseEntity<ApiResponse<ReviewResponseDTO>> getReviewById(
            @PathVariable Long id,
            HttpServletRequest servletRequest) {
        
        log.info("Fetching review by ID: {}", id);
        
        ReviewResponseDTO review = reviewService.getReviewById(id);
        
        return ResponseEntity.ok(
                ApiResponse.success("Review retrieved successfully", review, servletRequest.getRequestURI())
        );
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update a review")
    public ResponseEntity<ApiResponse<ReviewResponseDTO>> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequestDTO request,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            HttpServletRequest servletRequest) {
        
        log.info("Updating review: {}", id);
        
        // Usuario de prueba (sin Login)
        User user = new User();
        user.setId(1L);
        user.setUsername("usuario_prueba");
        user.setEmail("prueba@duoc.cl");
        
        ReviewResponseDTO response = reviewService.updateReview(id, request, user);
        
        return ResponseEntity.ok(
                ApiResponse.success("Review updated successfully", response, servletRequest.getRequestURI())
        );
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a review")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            HttpServletRequest servletRequest) {
        
        log.info("Deleting review: {}", id);
        
        User user = new User();
        user.setId(1L);
        user.setUsername("usuario_prueba");
        user.setEmail("prueba@duoc.cl");
        
        reviewService.deleteReview(id, user);
        
        return ResponseEntity.ok(
                ApiResponse.success("Review deleted successfully", null, servletRequest.getRequestURI())
        );
    }
}