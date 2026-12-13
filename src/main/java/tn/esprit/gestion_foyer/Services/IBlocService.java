package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Bloc;

import java.util.List;
import java.util.Optional;

public interface IBlocService {
    Bloc create(Bloc bloc);

    List<Bloc> findAll();

    Optional<Bloc> findById(Long id);

    Optional<Bloc> update(Long id, Bloc bloc);

    boolean deleteById(Long id);
    Bloc affecterChambresABloc(List<Long> numChambre, Long idBloc);
}
