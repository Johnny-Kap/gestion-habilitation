package com.example.gestion_habilitation.service.imple;
import com.example.gestion_habilitation.dto.ApplicationRequest;
import com.example.gestion_habilitation.dto.ApplicationResponse;
import com.example.gestion_habilitation.exception.BusinessException;
import com.example.gestion_habilitation.exception.ConflictException;
import com.example.gestion_habilitation.exception.ResourceNotFoundException;
import com.example.gestion_habilitation.model.Application;
import com.example.gestion_habilitation.repository.ApplicationRepository;
import com.example.gestion_habilitation.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    @Override
    public ApplicationResponse creerApplication(ApplicationRequest request) {
        Application application = Application.builder()
                .nom(request.getNom())
                .description(request.getDescription())
                .version(request.getVersion())
                .url(request.getUrl())
                .icone(request.getIcone())
                .statut(request.getStatut())
                .actif(request.getActif() != null ? request.getActif() : true)
                .build();

        try {
            Application savedApplication = applicationRepository.save(application);
            return mapToResponse(savedApplication);
        } catch (DataIntegrityViolationException e) {
            if (e.getMessage().contains("nom") || e.getMessage().contains("unique")) {
                throw new ConflictException("Le nom de l'application doit être unique");
            }
            throw new BusinessException("Erreur lors de la création de l'application: " + e.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse obtenirApplicationParId(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application non trouvée avec l'ID: " + id));
        return mapToResponse(application);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> obtenirToutesLesApplications() {
        return applicationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApplicationResponse mettreAJourApplication(Long id, ApplicationRequest request) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application non trouvée avec l'ID: " + id));

        application.setNom(request.getNom());
        application.setDescription(request.getDescription());
        application.setVersion(request.getVersion());
        application.setUrl(request.getUrl());
        application.setIcone(request.getIcone());
        application.setStatut(request.getStatut());
        if (request.getActif() != null) {
            application.setActif(request.getActif());
        }

        Application updatedApplication = applicationRepository.save(application);
        return mapToResponse(updatedApplication);
    }

    @Override
    public void supprimerApplication(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application non trouvée avec l'ID: " + id));

        // Dissocier de tous les profils avant suppression
        application.getProfils().forEach(profil -> profil.retirerApplication(application));

        applicationRepository.delete(application);
    }

    @Override
    public void activerDesactiverApplication(Long id, Boolean actif) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application non trouvée avec l'ID: " + id));

        application.setActif(actif);
        applicationRepository.save(application);
    }

    private ApplicationResponse mapToResponse(Application application) {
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
