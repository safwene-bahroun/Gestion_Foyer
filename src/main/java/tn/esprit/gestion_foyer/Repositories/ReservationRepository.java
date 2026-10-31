package tn.esprit.gestion_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.gestion_foyer.Entities.Reservation;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Date;

@Repository
public interface ReservationRepository extends  JpaRepository<Reservation, String> {
    
    List<Reservation> findByAnneUniversiteBetween(Date dateDebut, Date dateFin);
    
}
