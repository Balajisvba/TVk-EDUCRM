package com.stms.repository;

import com.stms.entity.TrainingProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingProgressRepository extends JpaRepository<TrainingProgress, Long> {
    List<TrainingProgress> findByBatchIdOrderByDayNumberAsc(Long batchId);
    List<TrainingProgress> findByBatchIdAndTrainerIdOrderByDayNumberAsc(Long batchId, Long trainerId);
}
