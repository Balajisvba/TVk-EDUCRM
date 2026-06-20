package com.stms.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TrainerRequest {

    @NotBlank(message = "Trainer name is required")
    private String trainerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^\\d{10}$", message = "Mobile number must be exactly 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Technology is required")
    private String technology;

    @NotNull(message = "Experience is required")
    @Min(value = 0, message = "Experience cannot be negative")
    private Integer experienceYears;

    private Boolean isActive;
}
