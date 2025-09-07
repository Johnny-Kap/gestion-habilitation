package com.example.gestion_habilitation.service;
import com.example.gestion_habilitation.dto.ApplicationRequest;
import com.example.gestion_habilitation.dto.ApplicationResponse;
import java.util.List;

public interface ApplicationService {

    ApplicationResponse creerApplication(ApplicationRequest request);
    ApplicationResponse obtenirApplicationParId(Long id);
    List<ApplicationResponse> obtenirToutesLesApplications();
    ApplicationResponse mettreAJourApplication(Long id, ApplicationRequest request);
    void supprimerApplication(Long id);
    void activerDesactiverApplication(Long id, Boolean actif);
}
