package com.example.gestion_habilitation.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String description;
    private String version;
    private String url;
    private String icone;
    private String statut;

    @Builder.Default
    private Boolean actif = true;
}
