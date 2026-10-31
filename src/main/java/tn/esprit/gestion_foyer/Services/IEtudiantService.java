package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface IEtudiantService {
    Etudiant create(Etudiant etudiant);

    List<Etudiant> findAll();

    Optional<Etudiant> findById(Long id);

    Optional<Etudiant> update(Long id, Etudiant etudiant);

    boolean deleteById(Long id);
}
