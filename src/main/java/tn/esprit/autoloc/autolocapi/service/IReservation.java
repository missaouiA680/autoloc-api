package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservation {
    List<Reservation> findAll();
    Reservation findById(Long id);
    Reservation create(Reservation reservation);
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);

    // Partie V — Q14
    List<Reservation> findByDateDebutAfter(LocalDate date);
}
