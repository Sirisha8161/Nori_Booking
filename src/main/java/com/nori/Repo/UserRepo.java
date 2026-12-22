package com.nori.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nori.Entity.UserDetails;

public interface UserRepo extends JpaRepository<UserDetails, Integer>{
    Optional<UserDetails> findByEmailId(String emailId);
}
