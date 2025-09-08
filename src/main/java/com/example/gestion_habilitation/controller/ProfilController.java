package com.example.gestion_habilitation.controller;
import com.example.gestion_habilitation.dto.ProfilRequest;
import com.example.gestion_habilitation.dto.ApiResponse;
import com.example.gestion_habilitation.dto.ProfilResponse;
import com.example.gestion_habilitation.dto.ProfilSimpleResponse;
import com.example.gestion_habilitation.service.ProfilService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/profils")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class ProfilController {

    private final ProfilService profilService;

    @Operation(
            summary = "Créer un nouveau profil",
            description = "Permet de créer un nouveau profil utilisateur avec des applications associées"
    )
    @PostMapping
    public ResponseEntity<ApiResponse<ProfilResponse>> creerProfil(
            @Parameter(description = "Données du profil à créer", required = true)
            @Valid @RequestBody ProfilRequest request) {
        ProfilResponse profil = profilService.creerProfil(request);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil créé avec succès", profil);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Obtenir un profil par ID",
            description = "Récupère les détails d'un profil spécifique"
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfilResponse>> obtenirProfil(
            @Parameter(description = "ID du profil", required = true, example = "1")
            @PathVariable Long id) {
        ProfilResponse profil = profilService.obtenirProfilParId(id);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil trouvé", profil);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Obtenir un profil avec ses applications",
            description = "Récupère un profil avec la liste complète de ses applications associées"
    )
    @GetMapping("/{id}/avec-applications")
    public ResponseEntity<ApiResponse<ProfilResponse>> obtenirProfilAvecApplications(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long id) {
        ProfilResponse profil = profilService.obtenirProfilAvecApplications(id);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil avec applications trouvé", profil);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Lister tous les profils",
            description = "Récupère la liste simplifiée de tous les profils"
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProfilSimpleResponse>>> obtenirTousLesProfils() {
        List<ProfilSimpleResponse> profils = profilService.obtenirTousLesProfils();
        ApiResponse<List<ProfilSimpleResponse>> response = new ApiResponse<>(true, "Liste des profils", profils);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Mettre à jour un profil",
            description = "Permet de mettre à jour un profil"
    )
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfilResponse>> mettreAJourProfil(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long id,
            @Parameter(description = "Données du profil", required = true)
            @Valid @RequestBody ProfilRequest request) {
        ProfilResponse profil = profilService.mettreAJourProfil(id, request);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil mis à jour avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Supprimer un profil",
            description = "Permet de supprimer un profil"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerProfil(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long id) {
        profilService.supprimerProfil(id);
        ApiResponse<Void> response = new ApiResponse<>(true, "Profil supprimé avec succès", null);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Associer des applications à un profil",
            description = "Associe une liste d'applications à un profil existant"
    )
    @PostMapping("/{profilId}/applications")
    public ResponseEntity<ApiResponse<ProfilResponse>> associerApplications(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long profilId,
            @Parameter(description = "Liste des IDs des applications à associer", required = true)
            @RequestBody List<Long> applicationIds) {
        ProfilResponse profil = profilService.associerApplications(profilId, applicationIds);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Applications associées avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Dissocier une application d'un profil",
            description = "Retire l'association entre une application et un profil"
    )
    @DeleteMapping("/{profilId}/applications/{applicationId}")
    public ResponseEntity<ApiResponse<ProfilResponse>> dissocierApplication(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long profilId,
            @Parameter(description = "ID de l'application à dissocier", required = true)
            @PathVariable Long applicationId) {
        ProfilResponse profil = profilService.dissocierApplication(profilId, applicationId);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Application dissociée avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Activer/Désactiver un profil",
            description = "Désactive/Active un profil"
    )
    @PatchMapping("/{id}/activation")
    public ResponseEntity<ApiResponse<Void>> activerDesactiverProfil(
            @Parameter(description = "ID du profil", required = true)
            @PathVariable Long id,
            @Parameter(description = "Nouveau statut (true=actif, false=inactif)", required = true)
            @RequestParam Boolean actif) {
        profilService.activerDesactiverProfil(id, actif);
        String message = actif ? "Profil activé avec succès" : "Profil désactivé avec succès";
        ApiResponse<Void> response = new ApiResponse<>(true, message, null);
        return ResponseEntity.ok(response);
    }
}
