package com.tekton.sample.hexagonal.infra.outputadapter.persistence.adapter;

import com.tekton.sample.hexagonal.application.port.output.CallHistoryRepositoryPort;
import com.tekton.sample.hexagonal.domain.model.CallHistory;
import com.tekton.sample.hexagonal.infra.outputadapter.persistence.jpa.JpaCallHistoryRepository;
import com.tekton.sample.hexagonal.infra.outputadapter.persistence.jpa.entity.CallHistoryEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CallHistoryRepositoryAdapter implements CallHistoryRepositoryPort {

    private final JpaCallHistoryRepository jpa;

    @Override
    @Async // persiste asincronicamente
    public void save(CallHistory callHistory) {
        CallHistoryEntity entity = CallHistoryEntity.builder()
                .id(callHistory.id())
                .timestamp(callHistory.timestamp())
                .endpoint(callHistory.endpoint())
                .requestPayload(callHistory.requestPayload())
                .responsePayload(callHistory.responsePayload())
                .success(callHistory.success())
                .build();
        jpa.save(entity);
    }

    @Override
    public Page<CallHistory> findAll(Pageable pageable) {
        Page<CallHistoryEntity> page = jpa.findAll(pageable);
        return new PageImpl<>(
                page.stream()
                        .map(e -> new CallHistory(e.getId(), e.getTimestamp(), e.getEndpoint(),
                                e.getRequestPayload(), e.getResponsePayload(), e.isSuccess()))
                        .collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }
}
