package controller;

import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class FallController {
    @RequestMapping("/circuitBreaker/fallback")
    public Mono<ResponseEntity<String>> circuiltBreakerFallback(){
        return Mono.just(ResponseEntity
            .status(HttpStatus.SC_SERVICE_UNAVAILABLE)
            .body("Food service is temporarily unavailable. Please try again later."));
    }
}
