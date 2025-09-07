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

import java.util.List;

@RestController
@RequestMapping("/api/profils")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class ProfilController {

    private final ProfilService profilService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProfilResponse>> creerProfil(@Valid @RequestBody ProfilRequest request) {
        ProfilResponse profil = profilService.creerProfil(request);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil créé avec succès", profil);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfilResponse>> obtenirProfil(@PathVariable Long id) {
        ProfilResponse profil = profilService.obtenirProfilParId(id);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil trouvé", profil);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/avec-applications")
    public ResponseEntity<ApiResponse<ProfilResponse>> obtenirProfilAvecApplications(@PathVariable Long id) {
        ProfilResponse profil = profilService.obtenirProfilAvecApplications(id);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil avec applications trouvé", profil);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProfilSimpleResponse>>> obtenirTousLesProfils() {
        List<ProfilSimpleResponse> profils = profilService.obtenirTousLesProfils();
        ApiResponse<List<ProfilSimpleResponse>> response = new ApiResponse<>(true, "Liste des profils", profils);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProfilResponse>> mettreAJourProfil(
            @PathVariable Long id, @Valid @RequestBody ProfilRequest request) {
        ProfilResponse profil = profilService.mettreAJourProfil(id, request);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Profil mis à jour avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerProfil(@PathVariable Long id) {
        profilService.supprimerProfil(id);
        ApiResponse<Void> response = new ApiResponse<>(true, "Profil supprimé avec succès", null);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{profilId}/applications")
    public ResponseEntity<ApiResponse<ProfilResponse>> associerApplications(
            @PathVariable Long profilId, @RequestBody List<Long> applicationIds) {
        ProfilResponse profil = profilService.associerApplications(profilId, applicationIds);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Applications associées avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{profilId}/applications/{applicationId}")
    public ResponseEntity<ApiResponse<ProfilResponse>> dissocierApplication(
            @PathVariable Long profilId, @PathVariable Long applicationId) {
        ProfilResponse profil = profilService.dissocierApplication(profilId, applicationId);
        ApiResponse<ProfilResponse> response = new ApiResponse<>(true, "Application dissociée avec succès", profil);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activation")
    public ResponseEntity<ApiResponse<Void>> activerDesactiverProfil(
            @PathVariable Long id, @RequestParam Boolean actif) {
        profilService.activerDesactiverProfil(id, actif);
        String message = actif ? "Profil activé avec succès" : "Profil désactivé avec succès";
        ApiResponse<Void> response = new ApiResponse<>(true, message, null);
        return ResponseEntity.ok(response);
    }
}
