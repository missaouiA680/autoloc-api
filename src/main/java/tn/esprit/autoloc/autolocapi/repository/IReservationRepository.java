package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Partie V — Q14 : Rechercher les réservations dont la date de début est postérieure à une date donnée
    List<Reservation> findByDateDebutAfter(LocalDate date);
}
