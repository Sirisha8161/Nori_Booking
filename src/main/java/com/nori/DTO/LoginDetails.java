package com.nori.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDetails {
	@NotBlank(message = "Enter should be not blank")
	@Email(message = "Enter valid EmailId")
private String emailId;
	@Size(min = 6,message = "Enter valid password")
	@NotBlank
private String password;
}
