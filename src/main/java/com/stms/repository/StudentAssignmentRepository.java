package com.stms.repository;

import com.stms.entity.StudentAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentAssignmentRepository extends JpaRepository<StudentAssignment, Long> {
    List<StudentAssignment> findByStudentId(Long studentId);
    List<StudentAssignment> findByTrainerId(Long trainerId);
    List<StudentAssignment> findByBatchId(Long batchId);
}
