package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Foyer;

import java.util.List;
import java.util.Optional;

public interface IFoyerService {
    Foyer create(Foyer foyer);

    List<Foyer> findAll();

    Optional<Foyer> findById(Long id);

    Optional<Foyer> update(Long id, Foyer foyer);

    boolean deleteById(Long id);
    Foyer ajouterFoyerEtAffecterAUniversite(long idUniversite, Foyer foyer) ;


}
