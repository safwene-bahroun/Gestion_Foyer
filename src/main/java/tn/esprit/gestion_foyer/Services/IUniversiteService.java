package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Universite;

import java.util.List;
import java.util.Optional;

public interface IUniversiteService {
    Universite create(Universite universite);

    List<Universite> findAll();

    Optional<Universite> findById(Long id);

    Optional<Universite> update(Long id, Universite universite);

    boolean deleteById(Long id);
    Universite affecterFoyerAUniversite (long idFoyer, String nomUniversite) ;
    Universite desaffecterFoyerAUniversite (long idUniversite) ;



}
