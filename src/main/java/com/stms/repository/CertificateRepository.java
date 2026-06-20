package com.stms.repository;

import com.stms.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    Optional<Certificate> findByStudentId(Long studentId);
    Optional<Certificate> findByCertificateNumber(String certificateNumber);
}
