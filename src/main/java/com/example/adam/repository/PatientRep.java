package com.example.adam.repository;

import com.example.adam.Domain.Medecin;
import com.example.adam.Domain.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRep extends JpaRepository<Patient, Long> {
}
