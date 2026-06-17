package org.example.usrmsapp.dto;

import lombok.Builder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

@Builder
public record StudentRequest(
    @NotBlank(message = "Matric number is required")
    String matricNumber,

    @NotBlank(message = "First name is required")
    String firstName,

    @NotBlank(message = "Last name is required")
    String lastName,

    @PastOrPresent(message = "Date of admission must be in the past or present")
    LocalDate dateOfAdmission
) {}
