package com.nori.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nori.DTO.BookingDetails;
import com.nori.DTO.LoginDetails;
import com.nori.DTO.RegistrationDetails;
import com.nori.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/nori")
@CrossOrigin(origins = "*")
public class UserController {
	@Autowired
private UserService userService;
	
	//========  Registration  ===================
	@PostMapping("/register")
	public ResponseEntity<String> registration(@Valid @RequestBody RegistrationDetails rd)
	{
		return userService.registration(rd);
	}
	
	//============= Login ===================
	@PostMapping("/login")

	public ResponseEntity<String> login (@Valid @RequestBody LoginDetails ld)
	{
		return userService.login(ld);
	}
	//=========== Booking =================
	@PostMapping("/booking")

	public ResponseEntity<BookingDetails> booking(@Valid @RequestBody BookingDetails bookingDetails)
	{
		return userService.bookingDetails(bookingDetails);
	}
}
