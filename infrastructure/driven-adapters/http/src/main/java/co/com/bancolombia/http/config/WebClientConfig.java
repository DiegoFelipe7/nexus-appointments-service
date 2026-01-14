package co.com.bancolombia.http.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {
    private final WebClientProperties properties;

    @Bean
    public WebClient webClient() {
        return WebClient
                .builder()
                .baseUrl(properties.baseUrl())
                .build();
    }
}
