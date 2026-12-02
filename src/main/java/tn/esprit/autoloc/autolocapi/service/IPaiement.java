package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Paiement;
import java.util.List;

public interface IPaiement {
    List<Paiement> findAll();
    Paiement findById(Long id);
}
