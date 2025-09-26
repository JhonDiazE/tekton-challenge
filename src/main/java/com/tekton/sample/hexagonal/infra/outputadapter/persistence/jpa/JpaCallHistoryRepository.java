package com.tekton.sample.hexagonal.infra.outputadapter.persistence.jpa;

import com.tekton.sample.hexagonal.infra.outputadapter.persistence.jpa.entity.CallHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCallHistoryRepository extends JpaRepository<CallHistoryEntity, String> {
}
