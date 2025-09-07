package com.example.gestion_habilitation.repository;
import com.example.gestion_habilitation.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long>{

    Optional<Application> findByNom(String nom);

    List<Application> findByStatut(String statut);

    List<Application> findByActifTrue();

    List<Application> findByNomContainingIgnoreCase(String nom);

    @Query("SELECT DISTINCT a FROM Application a LEFT JOIN FETCH a.profils")
    List<Application> findAllWithProfils();

    @Query("SELECT a FROM Application a WHERE a.actif = true AND a.statut = :statut")
    List<Application> findActiveApplicationsByStatut(@Param("statut") String statut);
}
