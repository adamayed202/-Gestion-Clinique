package com.example.adam.Domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ManyToAny;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Clinique {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idClinique;
    private String nomClinique;
    private String adresse;
    private int telephone ;
    @ManyToMany
    private List<Medecin>medecins;

}
