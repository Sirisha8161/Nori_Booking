package com.nori.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;	
import lombok.Setter;

@Getter
@Setter
public class BookingDetails {
	
	private String bookingId;
	private String roomNumber;	
	@Size(min = 3,max = 50)
private String firstName;
private String lastName;
@Email
private String emailId;

@NotBlank
@Pattern(regexp = "^[6-9]\\d{9}$",
         message = "Mobile number must be 10 digits")
private String mobileNumber; 
@Min(1)
private int no_Of_Rooms;
@Min(1)
private int adults;
@Min(0)
private int childrens;
private LocalDate checkInDate;
private LocalDate checkOutDate;
private double amountPayed; 
}
