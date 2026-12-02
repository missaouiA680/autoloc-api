package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.service.IReservation;
import tn.esprit.autoloc.autolocapi.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {

    private final IReservation reservationService;

    @Autowired
    public ReservationController(IReservation reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    @Operation(summary = "Lister toutes les réservations — retourne ReservationResponseDto")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    public List<ReservationResponseDto> findAll() {
        return reservationService.getAllReservationDto();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation par ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
        @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    public Reservation findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return reservationService.findById(id);
    }

    @GetMapping("/client/{idClient}")
    @Operation(summary = "Consulter les réservations d'un client")
    @ApiResponse(responseCode = "200", description = "Liste des réservations du client")
    public List<ReservationResponseDto> getByClient(
            @Parameter(description = "Identifiant du client") @PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Réservation créée"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Réservation modifiée"),
        @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Réservation supprimée"),
        @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    public void deleteById(@PathVariable Long id) { reservationService.deleteById(id); }

    @GetMapping("/search/date-debut-apres")
    @Operation(summary = "Réservations dont la date de début est postérieure à une date")
    @ApiResponse(responseCode = "200", description = "Liste des réservations trouvées")
    public List<Reservation> findByDateDebutAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutAfter(date);
    }
}
