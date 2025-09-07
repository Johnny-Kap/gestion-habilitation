package com.example.gestion_habilitation.service.imple;
import com.example.gestion_habilitation.dto.ProfilRequest;
import com.example.gestion_habilitation.dto.ApplicationResponse;
import com.example.gestion_habilitation.dto.ProfilResponse;
import com.example.gestion_habilitation.dto.ProfilSimpleResponse;
import com.example.gestion_habilitation.exception.ResourceNotFoundException;
import com.example.gestion_habilitation.model.Application;
import com.example.gestion_habilitation.model.Profil;
import com.example.gestion_habilitation.repository.ApplicationRepository;
import com.example.gestion_habilitation.repository.ProfilRepository;
import com.example.gestion_habilitation.service.ProfilService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfilServiceImpl implements  ProfilService {

    private final ProfilRepository profilRepository;
    private final ApplicationRepository applicationRepository;

    @Override
    public ProfilResponse creerProfil(ProfilRequest request) {
        Profil profil = Profil.builder()
                .nom(request.getNom())
                .description(request.getDescription())
                .typeProfil(request.getTypeProfil())
                .actif(request.getActif() != null ? request.getActif() : true)
                .build();

        // Associer les applications si spécifiées
        if (request.getApplicationIds() != null && !request.getApplicationIds().isEmpty()) {
            Set<Application> applications = new HashSet<>(
                    applicationRepository.findAllById(request.getApplicationIds())
            );
            profil.setApplications(applications);
        }

        Profil savedProfil = profilRepository.save(profil);
        return mapToDetailedResponse(savedProfil);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfilResponse obtenirProfilParId(Long id) {
        Profil profil = profilRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + id));
        return mapToDetailedResponse(profil);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfilResponse obtenirProfilAvecApplications(Long id) {
        Profil profil = profilRepository.findByIdWithApplications(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + id));

        return mapToDetailedResponseSafe(profil);
    }

    private ProfilResponse mapToDetailedResponseSafe(Profil profil) {
        List<ApplicationResponse> applicationResponses = new ArrayList<>();

        if (profil.getApplications() != null) {
            // Copier dans une nouvelle liste pour éviter ConcurrentModificationException
            List<Application> applications = new ArrayList<>(profil.getApplications());
            applicationResponses = applications.stream()
                    .map(this::mapApplicationToResponseSafe)
                    .collect(Collectors.toList());
        }

        return ProfilResponse.builder()
                .id(profil.getId())
                .nom(profil.getNom())
                .description(profil.getDescription())
                .typeProfil(profil.getTypeProfil())
                .actif(profil.getActif())
                .createdAt(profil.getCreatedAt())
                .updatedAt(profil.getUpdatedAt())
                .applications(applicationResponses)
                .nombreApplications(applicationResponses.size())
                .build();
    }

    private ApplicationResponse mapApplicationToResponseSafe(Application application) {
        int nombreProfils = 0;
        try {
            if (application.getProfils() != null) {
                nombreProfils = application.getProfils().size();
            }
        } catch (Exception e) {
            // Si erreur, ne pas inclure le nombre
            nombreProfils = 0;
        }

        return ApplicationResponse.builder()
                .id(application.getId())
                .nom(application.getNom())
                .description(application.getDescription())
                .version(application.getVersion())
                .url(application.getUrl())
                .icone(application.getIcone())
                .statut(application.getStatut())
                .actif(application.getActif())
                .createdAt(application.getCreatedAt())
                .updatedAt(application.getUpdatedAt())
                .nombreProfils(nombreProfils)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProfilSimpleResponse> obtenirTousLesProfils() {
        List<Profil> profils = profilRepository.findAll();
        return profils.stream()
                .map(this::mapToSimpleResponseSafe)
                .collect(Collectors.toList());
    }

    private ProfilSimpleResponse mapToSimpleResponseSafe(Profil profil) {
        // Initialiser la collection de manière lazy et thread-safe
        int nombreApplications = 0;
        try {
            if (profil.getApplications() != null) {
                nombreApplications = profil.getApplications().size();
            }
        } catch (Exception e) {
            // Si erreur de lazy loading, faire une requête séparée
            nombreApplications = profilRepository.countApplicationsByProfilId(profil.getId());
        }

        return ProfilSimpleResponse.builder()
                .id(profil.getId())
                .nom(profil.getNom())
                .description(profil.getDescription())
                .typeProfil(profil.getTypeProfil())
                .actif(profil.getActif())
                .nombreApplications(nombreApplications)
                .build();
    }

    @Override
    public ProfilResponse mettreAJourProfil(Long id, ProfilRequest request) {
        Profil profil = profilRepository.findByIdWithApplications(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + id));

        profil.setNom(request.getNom());
        profil.setDescription(request.getDescription());
        profil.setTypeProfil(request.getTypeProfil());
        if (request.getActif() != null) {
            profil.setActif(request.getActif());
        }

        // Mettre à jour les applications associées
        if (request.getApplicationIds() != null) {
            // Vider les associations actuelles
            profil.getApplications().clear();

            // Ajouter les nouvelles associations
            if (!request.getApplicationIds().isEmpty()) {
                Set<Application> applications = new HashSet<>(
                        applicationRepository.findAllById(request.getApplicationIds())
                );
                profil.setApplications(applications);
            }
        }

        Profil updatedProfil = profilRepository.save(profil);
        return mapToDetailedResponse(updatedProfil);
    }

    @Override
    public void supprimerProfil(Long id) {
        Profil profil = profilRepository.findByIdWithApplications(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + id));

        // Dissocier toutes les applications avant suppression
        profil.getApplications().clear();
        profilRepository.save(profil);

        profilRepository.delete(profil);
    }

    @Override
    public ProfilResponse associerApplications(Long profilId, List<Long> applicationIds) {
        Profil profil = profilRepository.findByIdWithApplications(profilId)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + profilId));

        List<Application> applications = applicationRepository.findAllById(applicationIds);

        if (applications.size() != applicationIds.size()) {
            throw new ResourceNotFoundException("Une ou plusieurs applications non trouvées");
        }

        applications.forEach(profil::ajouterApplication);

        Profil updatedProfil = profilRepository.save(profil);
        return mapToDetailedResponse(updatedProfil);
    }

    @Override
    public ProfilResponse dissocierApplication(Long profilId, Long applicationId) {
        Profil profil = profilRepository.findByIdWithApplications(profilId)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + profilId));

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application non trouvée avec l'ID: " + applicationId));

        profil.retirerApplication(application);

        Profil updatedProfil = profilRepository.save(profil);
        return mapToDetailedResponse(updatedProfil);
    }

    @Override
    public void activerDesactiverProfil(Long id, Boolean actif) {
        Profil profil = profilRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil non trouvé avec l'ID: " + id));

        profil.setActif(actif);
        profilRepository.save(profil);
    }

    private ProfilSimpleResponse mapToSimpleResponse(Profil profil) {
        return ProfilSimpleResponse.builder()
                .id(profil.getId())
                .nom(profil.getNom())
                .description(profil.getDescription())
                .typeProfil(profil.getTypeProfil())
                .actif(profil.getActif())
                .nombreApplications(profil.getApplications().size())
                .build();
    }

    private ProfilResponse mapToDetailedResponse(Profil profil) {
        List<ApplicationResponse> applicationResponses = profil.getApplications()
                .stream()
                .map(this::mapApplicationToResponse)
                .collect(Collectors.toList());

        return ProfilResponse.builder()
                .id(profil.getId())
                .nom(profil.getNom())
                .description(profil.getDescription())
                .typeProfil(profil.getTypeProfil())
                .actif(profil.getActif())
                .createdAt(profil.getCreatedAt())
                .updatedAt(profil.getUpdatedAt())
                .applications(applicationResponses)
                .nombreApplications(applicationResponses.size())
                .build();
    }

    private ApplicationResponse mapApplicationToResponse(Application application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .nom(application.getNom())
                .description(application.getDescription())
                .version(application.getVersion())
                .url(application.getUrl())
                .icone(application.getIcone())
                .statut(application.getStatut())
                .actif(application.getActif())
                .createdAt(application.getCreatedAt())
                .updatedAt(application.getUpdatedAt())
                .nombreProfils(application.getProfils().size())
                .build();
    }
}
