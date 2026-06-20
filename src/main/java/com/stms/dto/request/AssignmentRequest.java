package com.stms.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssignmentRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Trainer ID is required")
    private Long trainerId;

    @NotNull(message = "Batch ID is required")
    private Long batchId;
}
