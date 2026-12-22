package com.nori.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nori.Entity.BookingDetails;

public interface BookingRepo extends JpaRepository<BookingDetails, Integer>{
}
