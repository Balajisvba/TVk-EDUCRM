package com.stms.entity;

import com.stms.audit.Auditable;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trainers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trainer extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "trainer_name", nullable = false)
    private String trainerName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "mobile_number", length = 15)
    private String mobileNumber;

    private String technology;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;
}
