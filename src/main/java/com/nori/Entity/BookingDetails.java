package com.nori.Entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "booking_details")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookingDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bookingId;
	
	private String roomNumber;
	@Column(nullable = false)
	private String firstName;
	@Column(nullable = false)
	private String lastName;
	@Column(nullable = false)
	private String emailId;
	@Column(nullable = false)
	private String mobileNumber;
	@Column(nullable = false)
	private int no_Of_Rooms;
	@Column(nullable = true)
	private int adults;
	@Column(nullable = true)
	private int childrens;
	@Column(nullable = true)
	private LocalDate checkInDate;
	@Column(nullable = true)
	private LocalDate checkOutDate;
	private double amountPayed;
	
	
}
