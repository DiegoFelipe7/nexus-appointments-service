package co.com.bancolombia.api.appointment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class AppointmentRouterRest {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(AppointmentHandler appointmentHandler) {
        return route(GET("/api/usecase/path"), appointmentHandler::listenGETUseCase)
                .andRoute(POST("/api/usecase/otherpath"), appointmentHandler::listenPOSTUseCase)
                .and(route(GET("/api/otherusercase/path"), appointmentHandler::listenGETOtherUseCase));
    }
}
