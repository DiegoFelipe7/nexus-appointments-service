package co.com.bancolombia.http.operations;

import co.com.bancolombia.http.config.WebClientProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class HttpService {
    private final WebClient webClient;
    private final ErrorWebExceptionHandler errorWebExceptionHandler;
    private final WebClientProperties props;

    public <T> Mono<T> get(
            String uri,
            Class<T> responseType,
            Map<String, String> headers
    ) {
        return webClient.get()
                .uri(uri)
                .headers(h -> h.setAll(headers))
                .retrieve()
                .bodyToMono(responseType)
                .retryWhen(
                        Retry.backoff(
                                props.retry(),
                                Duration.ofMillis(props.connectionTimeout()))
                ).doOnSuccess(success -> log.info("GET request to {} completed successfully", uri))
                .doOnError(error -> log.error("Error during GET request to {}: {}", uri, error.getMessage()));
    }
}
