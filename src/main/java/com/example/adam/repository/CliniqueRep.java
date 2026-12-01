package com.example.adam.repository;

import com.example.adam.Domain.Clinique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CliniqueRep extends JpaRepository<Clinique,Long> {
}
