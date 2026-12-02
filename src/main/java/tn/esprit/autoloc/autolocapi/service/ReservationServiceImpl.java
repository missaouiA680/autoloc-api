package tn.esprit.autoloc.autolocapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationServiceImpl implements IReservation {

    @Autowired
    private IReservationRepository reservationRepository;

    @Override
    public List<Reservation> findAll() { return reservationRepository.findAll(); }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation introuvable avec l'identifiant " + id));
    }

    @Override
    public Reservation create(Reservation reservation) { return reservationRepository.save(reservation); }

    @Override
    public Reservation update(Long id, Reservation reservation) {
        Reservation existing = findById(id);
        existing.setDateDebut(reservation.getDateDebut());
        existing.setDateFin(reservation.getDateFin());
        existing.setStatut(reservation.getStatut());
        existing.setClient(reservation.getClient());
        existing.setVehicule(reservation.getVehicule());
        existing.setAgence(reservation.getAgence());
        return reservationRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) { findById(id); reservationRepository.deleteById(id); }

    // Partie V — Q14
    @Override
    public List<Reservation> findByDateDebutAfter(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }
}
