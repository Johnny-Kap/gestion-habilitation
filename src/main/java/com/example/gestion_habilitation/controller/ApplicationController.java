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

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<ApiResponse<ApplicationResponse>> creerApplication(@Valid @RequestBody ApplicationRequest request) {
        ApplicationResponse application = applicationService.creerApplication(request);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application créée avec succès", application);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> obtenirApplication(@PathVariable Long id) {
        ApplicationResponse application = applicationService.obtenirApplicationParId(id);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application trouvée", application);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> obtenirToutesLesApplications() {
        List<ApplicationResponse> applications = applicationService.obtenirToutesLesApplications();
        ApiResponse<List<ApplicationResponse>> response = new ApiResponse<>(true, "Liste des applications", applications);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> mettreAJourApplication(
            @PathVariable Long id, @Valid @RequestBody ApplicationRequest request) {
        ApplicationResponse application = applicationService.mettreAJourApplication(id, request);
        ApiResponse<ApplicationResponse> response = new ApiResponse<>(true, "Application mise à jour avec succès", application);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimerApplication(@PathVariable Long id) {
        applicationService.supprimerApplication(id);
        ApiResponse<Void> response = new ApiResponse<>(true, "Application supprimée avec succès", null);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activation")
    public ResponseEntity<ApiResponse<Void>> activerDesactiverApplication(
            @PathVariable Long id, @RequestParam Boolean actif) {
        applicationService.activerDesactiverApplication(id, actif);
        String message = actif ? "Application activée avec succès" : "Application désactivée avec succès";
        ApiResponse<Void> response = new ApiResponse<>(true, message, null);
        return ResponseEntity.ok(response);
    }
}
