package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Repositories.ChambreRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ChambreServiceImpl implements IChambreService {
    private final ChambreRepository repository;

    public ChambreServiceImpl(ChambreRepository repository) {
        this.repository = repository;
    }

    @Override
    public Chambre create(Chambre chambre) {
        if (chambre == null) {
            throw new IllegalArgumentException("Chambre cannot be null");
        }

        chambre.setIdChambre(null);
        return repository.save(chambre);
    }

    @Override
    public List<Chambre> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Chambre> findById(Long id) {
        return id == null ? Optional.empty() : repository.findById(id);
    }

    @Override
    public Optional<Chambre> update(Long id, Chambre chambre) {
        if (id == null || chambre == null) {
            return Optional.empty();
        }

        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        chambre.setIdChambre(id);
        return Optional.of(repository.save(chambre));
    }

    @Override
    public boolean deleteById(Long id) {
        if (id == null || !repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
