package com.hospital.hospital_backend.repository;

import com.hospital.hospital_backend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Custom method to search patients by name (case-insensitive)
    List<Patient> findByNameContainingIgnoreCase(String name);
}
