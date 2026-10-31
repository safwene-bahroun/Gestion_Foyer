package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Chambre;

import java.util.List;
import java.util.Optional;

public interface IChambreService {
    Chambre create(Chambre chambre);

    List<Chambre> findAll();

    Optional<Chambre> findById(Long id);

    Optional<Chambre> update(Long id, Chambre chambre);

    boolean deleteById(Long id);
}
