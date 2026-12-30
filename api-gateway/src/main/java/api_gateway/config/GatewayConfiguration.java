package api_gateway.config;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class GatewayConfiguration {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes().
                route(
                    "restaurent-service",
                     r -> r.path("/restaurants/**")
                     .filters(filter->filter.rewritePath("/restaurants/?(?<remaining>.*)", "/${remaining}"))
                     .uri("lb://RESTAURENT-SERVICE")
                ).
                route(
                    "food-service",
                     r -> r.path("/foods/**")
                     .filters(filter->filter.rewritePath("/foods/?(?<remaining>.*)", "/${remaining}")
                     .circuitBreaker(circuitBreakerConfig->circuitBreakerConfig
                                                                            .setName("circuitBreakerFood")
                                                                            .setFallbackUri("forward:/circuitBreaker/fallback")))
                     .uri("lb://FOOD-SERVICE")
                ).
                build();
    }


    @Bean
    public RouterFunction<ServerResponse> fallbackRoute() {
        return RouterFunctions.route(
                RequestPredicates.path("/circuitBreaker/fallback"),
                request -> ServerResponse
                        .status(HttpStatus.SC_SERVICE_UNAVAILABLE)
                        .bodyValue("Food service is temporarily unavailable. Please try again later."));
    }
}
