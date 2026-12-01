package com.example.adam.Domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ManyToAny;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Medecin {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idMedecin;
    private String nomMedecin;
    @Enumerated(EnumType.STRING)
    private  Specialite specialite;
    private int telephone;
    private int prixConsultation;
    @ManyToMany (mappedBy="medecins")
    private List<Clinique>cliniques;
    @OneToMany(mappedBy = "medecin")
    private List<RendezVous> rendezVousList;

}
