package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByMarqueContaining(String marque);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    @Query("SELECT new tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO(" +
           "v.immatriculation, v.marque, v.modele, v.categorie, " +
           "CONCAT(v.tarifJournalier, ' DT/j'), v.statut) " +
           "FROM Vehicule v WHERE v.statut = :statut")
    List<VehiculeDTO> findVehiculeDtoByStatut(@Param("statut") StatutVehicule statut);
}
