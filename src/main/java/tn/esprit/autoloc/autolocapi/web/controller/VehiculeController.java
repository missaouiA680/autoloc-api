package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehicule;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehicule vehiculeService;

    @Autowired
    public VehiculeController(IVehicule vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    public List<Vehicule> findAll() { return vehiculeService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule par ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping("/{id}/dto")
    @Operation(summary = "Consulter un véhicule sous forme DTO (mapping manuel)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "VehiculeDTO trouvé"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public VehiculeDTO getVehiculeDto(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeService.getVehiculeDto(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Véhicule créé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Vehicule create(@RequestBody Vehicule vehicule) { return vehiculeService.create(vehicule); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
        @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public void deleteById(@PathVariable Long id) { vehiculeService.deleteById(id); }

    @GetMapping("/search/marque")
    @Operation(summary = "Rechercher par marque exacte")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules trouvés")
    public List<Vehicule> findByMarque(@RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/search/marque-like")
    @Operation(summary = "Rechercher par marque contenant une chaîne")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules trouvés")
    public List<Vehicule> findByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @GetMapping("/search/tarif-sup")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur à une valeur")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules trouvés")
    public List<Vehicule> findByTarifJournalierGreaterThan(@RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierGreaterThan(tarif);
    }

    @GetMapping("/search/marque-statut")
    @Operation(summary = "Rechercher par marque ET statut")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules trouvés")
    public List<Vehicule> findByMarqueAndStatut(@RequestParam String marque,
                                                @RequestParam StatutVehicule statut) {
        return vehiculeService.findByMarqueAndStatut(marque, statut);
    }

    @GetMapping("/search/disponibles-tarif-asc")
    @Operation(summary = "Véhicules disponibles classés par tarif croissant")
    @ApiResponse(responseCode = "200", description = "Liste triée des véhicules disponibles")
    public List<Vehicule> findDisponiblesTriesParTarif() {
        return vehiculeService.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @GetMapping("/dto/statut")
    @Operation(summary = "Projection JPQL — VehiculeDTO par statut")
    @ApiResponse(responseCode = "200", description = "Liste de VehiculeDTO")
    public List<VehiculeDTO> findVehiculeDtoByStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.findVehiculeDtoByStatut(statut);
    }
}
