package com.tekton.sample.hexagonal.domain.model;

import java.time.Instant;

public record CallHistory(String id,
                          Instant timestamp,
                          String endpoint,
                          String requestPayload,
                          String responsePayload,
                          boolean success) {
}
