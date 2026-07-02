package cl.duoc.review.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    
    @Bean
    public OpenAPI reviewOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Review Service API")
                        .description("Microservicio de Reseñas para el Proyecto DUOC")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipo DUOC")
                                .email("vi.cofref@profesor.duoc.cl")));
    }
}