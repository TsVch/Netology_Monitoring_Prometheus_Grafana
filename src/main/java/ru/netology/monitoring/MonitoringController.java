package ru.netology.monitoring;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MonitoringController {

    private final Counter customRequestsCounter;

    public MonitoringController(MeterRegistry meterRegistry) {
        this.customRequestsCounter = Counter.builder("custom_requests_total")
                .description("Total number of calls to the custom endpoint")
                .tag("endpoint", "/api/custom")
                .register(meterRegistry);
    }

    // HTTP 200 — успешный запрос.
    @GetMapping("/api/ok")
    public ResponseEntity<Map<String, String>> ok() {
        return ResponseEntity.ok(Map.of("status", "OK", "message", "Request completed"));
    }

    // HTTP 404 — ресурс не найден.
    @GetMapping("/api/not-found")
    public ResponseEntity<Map<String, String>> notFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("status", "NOT_FOUND", "message", "Resource not found"));
    }

    // HTTP 500 — имитация внутренней ошибки сервера.
    @GetMapping("/api/error")
    public ResponseEntity<Map<String, String>> error() {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("status", "ERROR", "message", "Simulated internal server error"));
    }

    // Кастомный счётчик увеличивается на единицу при каждом вызове.
    @GetMapping("/api/custom")
    public ResponseEntity<Map<String, Object>> custom() {
        customRequestsCounter.increment();

        return ResponseEntity.ok(Map.of(
                "message", "Custom metric recorded",
                "customRequestsTotal", customRequestsCounter.count()
        ));
    }
}
