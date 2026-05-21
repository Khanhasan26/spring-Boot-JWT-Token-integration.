package com.task1.project.hospitalManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task1.project.hospitalManagement.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient , Long>{

    Optional<Patient>findByEmail(String email);

    
    
}
