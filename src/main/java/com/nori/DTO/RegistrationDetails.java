package com.nori.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistrationDetails {
@Size(min = 3, max = 50)
private String firstName;
private String lastName;
@Email(message = "Invalid email format")
private String emailId;
@Past(message = "Date of birth must be in the past")
private LocalDate date_of_birth;
@Size(min = 6, message = "Password must be at least 6 characters")
private String password;
}
