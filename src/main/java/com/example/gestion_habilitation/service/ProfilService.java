package com.example.gestion_habilitation.service;
import com.example.gestion_habilitation.dto.ProfilRequest;
import com.example.gestion_habilitation.dto.ProfilResponse;
import com.example.gestion_habilitation.dto.ProfilSimpleResponse;
import java.util.List;

public interface ProfilService {

    ProfilResponse creerProfil(ProfilRequest request);
    ProfilResponse obtenirProfilParId(Long id);
    ProfilResponse obtenirProfilAvecApplications(Long id);
    List<ProfilSimpleResponse> obtenirTousLesProfils();
    ProfilResponse mettreAJourProfil(Long id, ProfilRequest request);
    void supprimerProfil(Long id);
    ProfilResponse associerApplications(Long profilId, List<Long> applicationIds);
    ProfilResponse dissocierApplication(Long profilId, Long applicationId);
    void activerDesactiverProfil(Long id, Boolean actif);
}
