package org.example.usrmsapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    @NotBlank(message = "Matric number is required")
    @Column(nullable = false, unique = true)
    private String matricNumber;

    @NotBlank(message = "First name is required")
    @Column(nullable = false)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Column(nullable = false)
    private String lastName;

    @PastOrPresent(message = "Date of admission must be in the past or present")
    private LocalDate dateOfAdmission;

    @ManyToMany(fetch = FetchType.LAZY)
    private Set<Course> enrolledCourses;
}
