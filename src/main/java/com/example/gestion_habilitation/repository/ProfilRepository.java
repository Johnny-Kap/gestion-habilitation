package com.example.gestion_habilitation.repository;
import com.example.gestion_habilitation.model.Profil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProfilRepository extends JpaRepository<Profil, Long>{

    Optional<Profil> findByNom(String nom);

    List<Profil> findByTypeProfil(String typeProfil);

    List<Profil> findByActifTrue();

    @Query("SELECT COUNT(pa) FROM Profil p JOIN p.applications pa WHERE p.id = :profilId")
    Integer countApplicationsByProfilId(@Param("profilId") Long profilId);

    @Query("SELECT p FROM Profil p")
    List<Profil> findAllProfilsOnly();

    @Query("SELECT DISTINCT p FROM Profil p LEFT JOIN FETCH p.applications WHERE p.id = :id")
    Optional<Profil> findByIdWithApplications(@Param("id") Long id);

    @Query("SELECT DISTINCT p FROM Profil p LEFT JOIN FETCH p.applications")
    List<Profil> findAllWithApplications();

    @Query("SELECT p FROM Profil p JOIN p.applications a WHERE a.id = :applicationId")
    List<Profil> findByApplicationId(@Param("applicationId") Long applicationId);

    @Query("SELECT p FROM Profil p WHERE p.actif = true AND p.typeProfil = :typeProfil")
    List<Profil> findActiveProfilsByType(@Param("typeProfil") String typeProfil);
}
