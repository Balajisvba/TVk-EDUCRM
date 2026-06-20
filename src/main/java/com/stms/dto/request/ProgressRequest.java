package com.stms.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProgressRequest {

    @NotNull(message = "Day number is required")
    @Min(value = 1, message = "Day number must be at least 1")
    private Integer dayNumber;

    @NotBlank(message = "Topic covered is required")
    private String topicCovered;

    private String description;

    private Boolean isCompleted = true;

    @NotNull(message = "Training date is required")
    private LocalDate trainingDate;
}
