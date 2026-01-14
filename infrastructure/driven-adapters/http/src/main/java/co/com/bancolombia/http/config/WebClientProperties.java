package co.com.bancolombia.http.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "adapters.http")
public record WebClientProperties(
        String baseUrl,
        long retry,
        long connectionTimeout
) {
}
