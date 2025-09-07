package com.example.gestion_habilitation.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfilResponse {

    private Long id;
    private String nom;
    private String description;
    private String typeProfil;
    private Boolean actif;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<ApplicationResponse> applications;
    private Integer nombreApplications;
}
