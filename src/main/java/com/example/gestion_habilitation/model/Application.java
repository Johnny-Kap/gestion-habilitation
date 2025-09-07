package com.example.gestion_habilitation.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true, exclude = {"profils"})
@ToString(exclude = {"profils"})
public class Application extends BaseEntity{

    @NotBlank(message = "Le nom de l'application est obligatoire")
    @Column(nullable = false, unique = true)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "version")
    private String version;

    @Column(name = "url")
    private String url;

    @Column(name = "icone")
    private String icone;

    @Column(name = "statut")
    private String statut;

    @Column(name = "actif")
    @Builder.Default
    private Boolean actif = true;

    // Relation Many-to-Many avec Profil
    @ManyToMany(mappedBy = "applications", fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private Set<Profil> profils = new HashSet<>();

    // Constructeur personnalisé
    public Application(String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.actif = true;
        this.profils = new HashSet<>();
    }

}
