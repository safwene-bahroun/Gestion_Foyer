package tn.esprit.gestion_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Entities.TypeChambre;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findAllByNumeroChambreIn(List<Long> numeroChambres);

    Optional<Chambre> findByReservationsIdReservation(String idReservation);

    @Query("SELECT c FROM Chambre c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "JOIN f.univerite u " +
            "WHERE u.nomUniversite = :nomUniversite " +
            "AND c.typeChambre = :type " +
            "AND c.idChambre NOT IN (" +
            "  SELECT c2.idChambre FROM Chambre c2 " +
            "  JOIN c2.reservations r " +
            "  WHERE r.estValide = true " +
            "  AND r.anneUniversite BETWEEN :dateDebut AND :dateFin" +
            ")")
    List<Chambre> findChambresNonReserveesParNomUniversiteEtTypeChambre(
            @Param("nomUniversite") String nomUniversite,
            @Param("type") TypeChambre type,
            @Param("dateDebut") Date dateDebut,
            @Param("dateFin") Date dateFin);
}
