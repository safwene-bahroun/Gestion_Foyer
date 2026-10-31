package tn.esprit.gestion_foyer.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.gestion_foyer.Entities.Bloc;
import org.springframework.stereotype.Repository;
@Repository
public interface BlocRepository  extends JpaRepository<Bloc, Long> {
    
}
