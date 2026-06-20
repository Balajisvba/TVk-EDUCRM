package com.stms.repository;

import com.stms.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
    Optional<Trainer> findByEmail(String email);
    Optional<Trainer> findByUserId(Long userId);
    List<Trainer> findByIsActiveTrue();
    long countByIsActiveTrue();
}
