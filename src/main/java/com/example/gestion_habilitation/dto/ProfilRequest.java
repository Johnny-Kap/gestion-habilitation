package com.example.gestion_habilitation.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfilRequest {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String description;
    private String typeProfil;

    @Builder.Default
    private Boolean actif = true;

    private List<Long> applicationIds;
}
