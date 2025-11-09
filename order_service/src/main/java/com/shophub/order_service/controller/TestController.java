package com.shophub.order_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final io.micrometer.tracing.Tracer tracer;
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(TestController.class);

    public TestController(io.micrometer.tracing.Tracer tracer) {
        this.tracer = tracer;
    }

    @GetMapping("/trace-test")
    public String traceTest() {
        log.info("🔥 Checking trace flow");
        return tracer.currentSpan() != null
                ? "TraceID=" + tracer.currentSpan().context().traceId()
                : "❌ No trace (bean inactive)";
    }
}

