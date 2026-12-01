package com.example.adam.repository;

import com.example.adam.Domain.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedecinRep extends JpaRepository<Medecin, Long> {
}
