package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import java.math.BigDecimal;
import java.util.List;

public interface IVehicule {
    List<Vehicule> findAll();
    Vehicule findById(Long id);
    Vehicule create(Vehicule vehicule);
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);

    // Partie I — Q1
    List<Vehicule> findByMarque(String marque);

    // Partie II — Q5
    List<Vehicule> findByMarqueContaining(String marque);

    // Partie III — Q8
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Partie IV — Q11
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Partie VI — Q17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}
