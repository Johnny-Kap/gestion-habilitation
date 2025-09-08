package com.example.gestion_habilitation.controller;
import com.example.gestion_habilitation.dto.ApplicationRequest;
import com.example.gestion_habilitation.dto.ApiResponse;
import com.example.gestion_habilitation.dto.ApplicationResponse;
import com.example.gestion_habilitation.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;

    @Operation(
            summary = "Créer une nouvelle application",
            description = "Permet de créer une nouvelle application dans le système"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Application créée avec succès",
                    content = @Content(schema = @Schema(implementation = ApplicationResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Données invalides"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "Application déjà existante"
            )
    })
    @PostMapping
    public ResponseEntity<ApiResponse<ApplicationResponse>> creerApplication(@Parameter(description = "Données de l'application à créer", required = true)
                                                                             @Valid @RequestBody ApplicationRequest request) {
        ApplicationResponse application = applicationService.creerApplication(request);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application créée avec succès", application);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Obtenir une application par ID",
            description = "Récupère les détails d'une application spécifique"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Application trouvée"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Application non trouvée"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> obtenirApplication(@Parameter(description = "ID de l'application", required = true, example = "1")
                                                                               @PathVariable Long id) {
        ApplicationResponse application = applicationService.obtenirApplicationParId(id);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application trouvée", application);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Lister toutes les applications",
            description = "Récupère la liste de toutes les applications"
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> obtenirToutesLesApplications() {
        List<ApplicationResponse> applications = applicationService.obtenirToutesLesApplications();
        ApiResponse<List<ApplicationResponse>> response = new ApiResponse<>(true, "Liste des applications", applications);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Mettre à jour une application",
            description = "Met à jour les informations d'une application existante"
    )
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> mettreAJourApplication(
            @Parameter(description = "ID de l'application", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouvelles données de l'application", required = true)
            @Valid @RequestBody ApplicationRequest request) {
        ApplicationResponse application = applicationService.mettreAJourApplication(id, request);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application mise à jour avec succès", application);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Supprimer une application",
            description = "Supprime définitivement une application du système"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerApplication(@Parameter(description = "ID de l'application à supprimer", required = true)
                                                                  @PathVariable Long id) {
        applicationService.supprimerApplication(id);
        ApiResponse<Void> response = new ApiResponse<>(true, "Application supprimée avec succès", null);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Activer/Désactiver une application",
            description = "Change le statut actif/inactif d'une application"
    )
    @PatchMapping("/{id}/activation")
    public ResponseEntity<ApiResponse<Void>> activerDesactiverApplication(
            @Parameter(description = "ID de l'application", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouveau statut (true=actif, false=inactif)", required = true)
            @RequestParam Boolean actif) {
        applicationService.activerDesactiverApplication(id, actif);
        String message = actif ? "Application activée avec succès" : "Application désactivée avec succès";
        ApiResponse<Void> response = new ApiResponse<>(true, message, null);
        return ResponseEntity.ok(response);
    }
}
