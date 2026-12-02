package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.service.IEquipement;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@Tag(name = "Équipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipement equipementService;

    @Autowired
    public EquipementController(IEquipement equipementService) {
        this.equipementService = equipementService;
    }

    @GetMapping
    @Operation(summary = "Lister tous les équipements")
    @ApiResponse(responseCode = "200", description = "Liste des équipements")
    public List<Equipement> findAll() {
        return equipementService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un équipement par ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Équipement trouvé"),
        @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    public Equipement findById(@Parameter(description = "Identifiant de l'équipement") @PathVariable Long id) {
        return equipementService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un équipement")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Équipement créé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Equipement create(@RequestBody Equipement equipement) {
        return equipementService.create(equipement);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un équipement")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Équipement modifié"),
        @ApiResponse(responseCode = "404", description = "Équipement introuvable"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Equipement update(@Parameter(description = "Identifiant de l'équipement") @PathVariable Long id,
                             @RequestBody Equipement equipement) {
        return equipementService.update(id, equipement);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un équipement")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Équipement supprimé"),
        @ApiResponse(responseCode = "404", description = "Équipement introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant de l'équipement") @PathVariable Long id) {
        equipementService.deleteById(id);
    }
}
