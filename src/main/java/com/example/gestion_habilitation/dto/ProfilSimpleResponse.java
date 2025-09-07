package com.example.gestion_habilitation.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfilSimpleResponse {

    private Long id;
    private String nom;
    private String description;
    private String typeProfil;
    private Boolean actif;
    private Integer nombreApplications;
}
