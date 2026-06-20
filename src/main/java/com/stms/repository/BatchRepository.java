package com.stms.repository;

import com.stms.entity.Batch;
import com.stms.enums.BatchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByTrainerId(Long trainerId);
    List<Batch> findByStatus(BatchStatus status);
}
