package com.hospital.hospital_backend.repository;

import com.hospital.hospital_backend.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BedRepository extends JpaRepository<Bed, Long> {
}
