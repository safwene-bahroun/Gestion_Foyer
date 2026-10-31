package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Foyer;
import tn.esprit.gestion_foyer.Repositories.FoyerRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FoyerServiceImpl implements IFoyerService {
    private final FoyerRepository repository;

    public FoyerServiceImpl(FoyerRepository repository) {
        this.repository = repository;
    }

    @Override
    public Foyer create(Foyer foyer) {
        foyer.setIdFoyer(null);
        return repository.save(foyer);
    }

    @Override
    public List<Foyer> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Foyer> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Foyer> update(Long id, Foyer foyer) {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        foyer.setIdFoyer(id);
        return Optional.of(repository.save(foyer));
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
