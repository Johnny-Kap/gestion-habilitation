package com.example.gestion_habilitation.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    @Schema(description = "Nom de l'application", example = "CRM Pro", required = true)
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @Schema(description = "Description de l'application", example = "Application de gestion de la relation client")
    private String description;

    @Schema(description = "Version de l'application", example = "1.2.0")
    private String version;

    @Schema(description = "URL d'accès à l'application", example = "https://crm.monentreprise.com")
    private String url;

    @Schema(description = "Classe CSS de l'icône", example = "fas fa-users")
    private String icone;

    @Schema(description = "Statut de l'application", example = "ACTIVE",
            allowableValues = {"ACTIVE", "INACTIVE", "MAINTENANCE", "DEVELOPMENT"})
    private String statut;

    @Schema(description = "Indique si l'application est active", example = "true")
    @Builder.Default
    private Boolean actif = true;
}
