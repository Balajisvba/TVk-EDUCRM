package com.stms.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRegisterRequest {

    @NotBlank(message = "Student name is required")
    private String studentName;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^\\d{10}$", message = "Mobile number must be exactly 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "College name is required")
    private String collegeName;

    @NotBlank(message = "Degree is required")
    private String degree;

    @NotNull(message = "Passout year is required")
    @Min(value = 2000, message = "Passout year must be after 2000")
    @Max(value = 2035, message = "Passout year must be realistic")
    private Integer passoutYear;

    @NotNull(message = "Course selection is required")
    private Long courseId;

    private String paymentStatus; // PAID, PENDING
}
