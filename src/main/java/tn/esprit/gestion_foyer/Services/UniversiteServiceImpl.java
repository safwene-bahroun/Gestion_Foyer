package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Universite;
import tn.esprit.gestion_foyer.Repositories.UniversiteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UniversiteServiceImpl implements IUniversiteService {
    private final UniversiteRepository repository;

    public UniversiteServiceImpl(UniversiteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Universite create(Universite universite) {
        universite.setIdUniversite(null);
        return repository.save(universite);
    }

    @Override
    public List<Universite> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Universite> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Universite> update(Long id, Universite universite) {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        universite.setIdUniversite(id);
        return Optional.of(repository.save(universite));
    }

    @Override
    public boolean deleteById(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
