package com.example.adam.repository;

import com.example.adam.Domain.Medecin;
import com.example.adam.Domain.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RendezVousRep extends JpaRepository<RendezVous, Long> {
}
