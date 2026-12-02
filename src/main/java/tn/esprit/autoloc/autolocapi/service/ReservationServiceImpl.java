package tn.esprit.autoloc.autolocapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationMapper;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationResponseDto;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements IReservation {

    @Autowired
    private IReservationRepository reservationRepository;

    @Autowired
    private ReservationMapper reservationMapper;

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

    @Override
    public List<Reservation> findByDateDebutAfter(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<ReservationResponseDto> getAllReservationDto() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponseDto> getReservationsByClient(Long idClient) {
        return reservationRepository.findByClientIdClient(idClient)
                .stream()
                .map(reservationMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
