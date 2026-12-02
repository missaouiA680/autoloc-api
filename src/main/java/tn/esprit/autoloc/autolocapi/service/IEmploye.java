package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Employe;
import java.util.List;

public interface IEmploye {
    List<Employe> findAll();
    Employe findById(Long id);
    Employe create(Employe employe);
    Employe update(Long id, Employe employe);
    void deleteById(Long id);
}
