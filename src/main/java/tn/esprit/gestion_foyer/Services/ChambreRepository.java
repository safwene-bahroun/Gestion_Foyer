package tn.esprit.gestion_foyer.Services;

import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.Repository;
import tn.esprit.gestion_foyer.Entities.Chambre;

@NoRepositoryBean
interface ChambreRepository extends Repository<Chambre, Long> {
}
