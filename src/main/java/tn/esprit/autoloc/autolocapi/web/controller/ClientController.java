package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.service.IClient;
import tn.esprit.autoloc.autolocapi.web.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.web.dto.ClientResponseDto;

import java.util.List;

@RestController
@RequestMapping("/clients")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final IClient clientService;

    @Autowired
    public ClientController(IClient clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    @Operation(summary = "Lister tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    public List<Client> findAll() { return clientService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un client par ID — retourne ClientResponseDto")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Client trouvé"),
        @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    public ClientResponseDto getClientDto(@Parameter(description = "Identifiant du client") @PathVariable Long id) {
        return clientService.getClientDto(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un client via ClientRequestDto")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Client créé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public ClientResponseDto create(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.createFromDto(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Client modifié"),
        @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    public Client update(@PathVariable Long id, @RequestBody Client client) {
        return clientService.update(id, client);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un client")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Client supprimé"),
        @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    public void deleteById(@PathVariable Long id) { clientService.deleteById(id); }
}
