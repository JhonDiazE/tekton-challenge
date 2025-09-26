package com.tekton.sample.hexagonal.infra.outputadapter.persistence.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "call_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CallHistoryEntity {

    @Id
    private String id;

    private Instant timestamp;

    private String endpoint;

    @Column(columnDefinition = "text")
    private String requestPayload;

    @Column(columnDefinition = "text")
    private String responsePayload;

    private boolean success;

    @PrePersist
    public void prePersist() {
        if (Objects.isNull(id)) id = UUID.randomUUID().toString();
        if (Objects.isNull(timestamp)) timestamp = Instant.now();
    }
}
