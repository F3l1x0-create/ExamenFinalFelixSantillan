package cl.duoc.review.service;

import cl.duoc.review.dto.ApiResponse;
import cl.duoc.review.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    
    private final WebClient.Builder webClientBuilder;
    
    @Value("${services.login.url}")
    private String loginServiceUrl;
    
    public User validateTokenAndGetUser(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid authorization header");
        }
        
        String token = authHeader.substring(7);
        log.info("Validating token...");
        
        try {
            ApiResponse<User> response = webClientBuilder.build()
                    .get()
                    .uri(loginServiceUrl + "/api/v1/auth/validate")
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<ApiResponse<User>>() {})
                    .block();
            
            if (response == null || !response.isSuccess() || response.getData() == null) {
                throw new RuntimeException("Invalid or expired token");
            }
            
            log.info("Token validated for user: {}", response.getData().getUsername());
            return response.getData();
            
        } catch (Exception e) {
            log.error("Error validating token: {}", e.getMessage());
            throw new RuntimeException("Failed to validate token: " + e.getMessage());
        }
    }
}