package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import java.util.List;

public interface IMaintenance {
    List<Maintenance> findAll();
    Maintenance findById(Long id);
    Maintenance create(Maintenance maintenance);
    Maintenance update(Long id, Maintenance maintenance);
    void deleteById(Long id);
}
