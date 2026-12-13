package tn.esprit.gestion_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.gestion_foyer.Entities.Reservation;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Date;

@Repository
public interface ReservationRepository extends  JpaRepository<Reservation, String> {
    
    List<Reservation> findByAnneUniversiteBetween(Date dateDebut, Date dateFin);

    List<Reservation> findByEtudiantsCinAndEstValideTrue(Long cin);

    @Query("SELECT DISTINCT r FROM Universite u " +
            "JOIN u.foyer f " +
            "JOIN f.blocs b " +
            "JOIN b.chambres c " +
            "JOIN c.reservations r " +
            "WHERE u.nomUniversite = :nomUniversite " +
            "AND r.anneUniversite BETWEEN :dateDebut AND :dateFin")
    List<Reservation> findByAnneeUniversitaireAndNomUniversite(
            @Param("dateDebut") Date dateDebut,
            @Param("dateFin") Date dateFin,
            @Param("nomUniversite") String nomUniversite);
}
