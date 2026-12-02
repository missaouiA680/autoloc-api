package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Contrat;
import java.util.List;

public interface IContrat {
    List<Contrat> findAll();
    Contrat findById(Long id);
    Contrat create(Contrat contrat);
    Contrat update(Long id, Contrat contrat);
    void deleteById(Long id);
}
