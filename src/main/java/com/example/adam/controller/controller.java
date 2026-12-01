package com.example.adam.controller;

import com.example.adam.Domain.*;
import com.example.adam.service.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
 @RequestMapping("/api/Clinique")
public class controller {

    private final service service;

    public controller(service service) {
        this.service = service;
    }



    @PostMapping("/addClinique")
    public Clinique addClinique(
            @RequestBody Clinique clinique) {

        return service.addClinique(clinique);
    }

    @PostMapping("/addPatient")
    public Patient addPatient(
            @RequestBody Patient patient) {

        return service.addPatient(patient);
    }

    @PostMapping("/addMedecin/{idClinique}")
    public Medecin addMedecinAndAssignToClinique(
            @RequestBody Medecin medecin,
            @PathVariable Long idClinique) {

        return service.addMedecinAndAssignToClinique(medecin, idClinique);
    }

    @PostMapping("/addRDV/{idMedecin}/{idPatient}")
    public RendezVous addRDVAndAssignMedAndPatient(
            @RequestBody RendezVous rdv,
            @PathVariable Long idMedecin,
            @PathVariable Long idPatient) {
         return service.addRDVAndAssignMedAndPatient(rdv, idMedecin, idPatient);
    }
    @GetMapping("/getRDv/{idClinique}/{specialite}")
    public List<RendezVous> getRendezVousByCliniqueAndSpecialite(
            @PathVariable Long idClinique,
            @PathVariable Specialite specialite){
        return  service.getRendezVousByCliniqueAndSpecialite(idClinique ,specialite);

    }


}