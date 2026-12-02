package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;
import java.math.BigDecimal;
import java.util.List;

public interface IVehicule {
    List<Vehicule> findAll();
    Vehicule findById(Long id);
    Vehicule create(Vehicule vehicule);
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    VehiculeDTO getVehiculeDto(Long id);
    List<VehiculeDTO> findVehiculeDtoByStatut(StatutVehicule statut);
}
