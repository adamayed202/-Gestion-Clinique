package com.example.adam.service;

import com.example.adam.Domain.*;

import java.util.List;

public interface service {
    Clinique addClinique(Clinique clinique);
    Patient addPatient(Patient patient);
    Medecin addMedecinAndAssignToClinique(Medecin medecin , Long idClinique );
    RendezVous addRDVAndAssignMedAndPatient( RendezVous rdv , Long idPatient , Long idMedecin);
    List<RendezVous> getRendezVousByCliniqueAndSpecialite(Long idClinique, Specialite specialite);
}
