package com.nori.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nori.DTO.BookingDetails;
import com.nori.DTO.LoginDetails;
import com.nori.DTO.RegistrationDetails;
import com.nori.Entity.UserDetails;
import com.nori.Repo.BookingRepo;
import com.nori.Repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private BookingRepo bookingRepo;
	@Autowired
    private BCryptPasswordEncoder passwordEncoder;
	
	//============== Registration ============================
	public ResponseEntity<String> registration(RegistrationDetails rd) {

	    UserDetails entity = new UserDetails();
	    entity.setFirstName(rd.getFirstName());
	    entity.setLastName(rd.getLastName());
	    entity.setEmailId(rd.getEmailId());
	    entity.setDate_of_birth(rd.getDate_of_birth());

	    entity.setPassword(passwordEncoder.encode(rd.getPassword()));

	    userRepo.save(entity);

	    return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body("Registration successful");
	}

	//================== Login =============================
	public ResponseEntity<String> login(LoginDetails ld) {

	    UserDetails entity = userRepo.findByEmailId(ld.getEmailId())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    if (!passwordEncoder.matches(ld.getPassword(), entity.getPassword())) {
	        throw new RuntimeException("Invalid password");
	    }

	    return ResponseEntity.ok("Login successful");
	}
	
	//=========Booking Details=======================
	
	public ResponseEntity<BookingDetails> bookingDetails(BookingDetails bookingDetails) {

	    com.nori.Entity.BookingDetails entity = new com.nori.Entity.BookingDetails();
	    entity.setFirstName(bookingDetails.getFirstName());
	    entity.setLastName(bookingDetails.getLastName());
	    entity.setEmailId(bookingDetails.getEmailId());
	    entity.setMobileNumber(bookingDetails.getMobileNumber());
	    entity.setNo_Of_Rooms(bookingDetails.getNo_Of_Rooms());
	    entity.setAdults(bookingDetails.getAdults());
	    entity.setChildrens(bookingDetails.getChildrens());
	    entity.setCheckInDate(bookingDetails.getCheckInDate());
	    entity.setCheckOutDate(bookingDetails.getCheckOutDate());
	    entity.setRoomNumber(bookingDetails.getRoomNumber());
	    entity.setAmountPayed(bookingDetails.getAmountPayed());
	   
	    bookingRepo.save(entity);

	    // RETURN JSON
	    return ResponseEntity.status(HttpStatus.CREATED).body(bookingDetails);
	}
	
}
