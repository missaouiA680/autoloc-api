package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Equipement;
import java.util.List;

public interface IEquipement {
    List<Equipement> findAll();
    Equipement findById(Long id);
    Equipement create(Equipement equipement);
    Equipement update(Long id, Equipement equipement);
    void deleteById(Long id);
}
