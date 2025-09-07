package com.example.gestion_habilitation.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "profils")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true, exclude = {"applications"})
@ToString(exclude = {"applications"})
public class Profil extends BaseEntity{

    @NotBlank(message = "Le nom du profil est obligatoire")
    @Column(nullable = false, unique = true)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "type_profil")
    private String typeProfil;

    @Column(name = "actif")
    @Builder.Default
    private Boolean actif = true;

    // Relation Many-to-Many avec Application
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "profil_applications",
            joinColumns = @JoinColumn(name = "profil_id"),
            inverseJoinColumns = @JoinColumn(name = "application_id")
    )
    @JsonIgnoreProperties({"profils"})
    @Builder.Default
    private Set<Application> applications = new HashSet<>();

    // Constructeur personnalisé
    public Profil(String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.actif = true;
        this.applications = new HashSet<>();
    }

    // Méthodes utilitaires pour gérer les associations
    public void ajouterApplication(Application application) {
        if (this.applications == null) {
            this.applications = new HashSet<>();
        }
        this.applications.add(application);

        if (application.getProfils() == null) {
            application.setProfils(new HashSet<>());
        }
        application.getProfils().add(this);
    }

    public void retirerApplication(Application application) {
        if (this.applications != null) {
            this.applications.remove(application);
        }
        if (application.getProfils() != null) {
            application.getProfils().remove(this);
        }
    }

}
