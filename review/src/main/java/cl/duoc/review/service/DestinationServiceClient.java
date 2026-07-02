package cl.duoc.review.service;

import cl.duoc.review.dto.ApiResponse;
import cl.duoc.review.model.Destination;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class DestinationServiceClient {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${services.destination.url}")
    private String destinationServiceUrl;
    
    public Destination getDestinationById(Long id) {
        log.info("Fetching destination with ID: {}", id);
        
        try {
            ApiResponse<Destination> response = webClientBuilder.build()
                    .get()
                    .uri(destinationServiceUrl + "/api/v1/destinations/" + id)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiResponse<Destination>>() {})
                    .block();
            
            if (response == null || !response.isSuccess() || response.getData() == null) {
                throw new RuntimeException("Destination not found with ID: " + id);
            }
            
            log.info("Destination found: {}", response.getData().getName());
            return response.getData();
            
        } catch (Exception e) {
            log.error("Error fetching destination: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch destination: " + e.getMessage());
        }
    }
}