package tn.esprit.apigateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class FallbackController {

    @GetMapping("/fallback/candidat")
    public Mono<ResponseEntity>> candidatFallback() {
        return Mono.just(ResponseEntity.ok(Map.of(
                "message", "Service Candidat temporairement indisponible",
                "degraded", true
        )));
    }
}