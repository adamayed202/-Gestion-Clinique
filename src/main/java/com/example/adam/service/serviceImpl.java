package com.example.adam.service;

import com.example.adam.Domain.*;
import com.example.adam.repository.CliniqueRep;
import com.example.adam.repository.MedecinRep;
import com.example.adam.repository.PatientRep;
import com.example.adam.repository.RendezVousRep;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class serviceImpl implements service {

    private  final CliniqueRep cliniqueRep;
    private  final MedecinRep medecinRep;
    private  final PatientRep patientRep;
    private  final RendezVousRep rendezVousRep;

    public serviceImpl(CliniqueRep cliniqueRep, MedecinRep medecinRep, PatientRep patientRep, RendezVousRep rendezVousRep) {
        this.cliniqueRep = cliniqueRep;
        this.medecinRep = medecinRep;
        this.patientRep = patientRep;
        this.rendezVousRep = rendezVousRep;
    }

    @Override
    public Clinique addClinique(Clinique clinique)
    {
        return cliniqueRep.save(clinique);
    }

    @Override
    public Patient addPatient(Patient patient) {
        return patientRep.save(patient);
    }

    @Override
    public Medecin addMedecinAndAssignToClinique(Medecin medecin, Long idClinique) {

        Clinique c = cliniqueRep.findById(idClinique).orElse(null);
        List<Medecin> list=new ArrayList<>();
        list.add(medecin);
        if(c.getMedecins()==null) {
            c.setMedecins(list);
        }
        else {
            c.getMedecins().add(medecin);
        }
        return medecinRep.save(medecin);
    }
    @Override
    public RendezVous addRDVAndAssignMedAndPatient(RendezVous rdv, Long idPatient, Long idMedecin) {
        Medecin m = medecinRep.findById(idMedecin).orElse(null);
        Patient p = patientRep.findById(idPatient).orElse(null);
        rdv.setPatient(p);
        rdv.setMedecin(m);
        return rendezVousRep.save(rdv);
    }

    @Override
    public List<RendezVous> getRendezVousByCliniqueAndSpecialite(Long idClinique, Specialite specialite) {
        Clinique c = cliniqueRep.findById(idClinique).orElse(null);
        List<RendezVous> list=rendezVousRep.findAll();
        List<RendezVous> res=new ArrayList<>();
        for (RendezVous r:list){
            Medecin m =r.getMedecin();
            if(m.getCliniques()!=null){
                for (Clinique cc:m.getCliniques()){
                    if(c.equals(cc)&& m.getSpecialite().equals(specialite)){
                        res.add(r);
                    }
                }
            }
        }
        return res;
    }


}
