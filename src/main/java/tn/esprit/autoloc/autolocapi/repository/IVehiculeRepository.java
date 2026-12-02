package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Partie I — Q1 : Rechercher tous les véhicules ayant une marque précise
    List<Vehicule> findByMarque(String marque);

    // Partie II — Q5 : Rechercher les véhicules dont la marque contient une chaîne saisie
    List<Vehicule> findByMarqueContaining(String marque);

    // Partie III — Q8 : Rechercher les véhicules dont le tarif est supérieur à 100 DT
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Partie IV — Q11 : Rechercher les véhicules d'une marque donnée ET ayant le statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Partie VI — Q17 : Afficher les véhicules disponibles classés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}
