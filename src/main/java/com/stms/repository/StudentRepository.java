package com.stms.repository;

import com.stms.entity.Student;
import com.stms.enums.PaymentStatus;
import com.stms.enums.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByStudentId(String studentId);
    Optional<Student> findByUserId(Long userId);
    List<Student> findByStatus(StudentStatus status);
    List<Student> findByPaymentStatus(PaymentStatus paymentStatus);
    List<Student> findByTrainerId(Long trainerId);
    List<Student> findByBatchId(Long batchId);
    
    long countByStatus(StudentStatus status);
    long countByPaymentStatus(PaymentStatus paymentStatus);
}
