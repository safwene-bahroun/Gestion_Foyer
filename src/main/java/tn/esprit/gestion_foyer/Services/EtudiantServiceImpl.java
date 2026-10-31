package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Etudiant;
import tn.esprit.gestion_foyer.Repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EtudiantServiceImpl implements IEtudiantService {
    private final EtudiantRepository repository;

    public EtudiantServiceImpl(EtudiantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Etudiant create(Etudiant etudiant) {
        etudiant.setIdEtudiant(null);
        return repository.save(etudiant);
    }

    @Override
    public List<Etudiant> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Etudiant> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Etudiant> update(Long id, Etudiant etudiant) {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        etudiant.setIdEtudiant(id);
        return Optional.of(repository.save(etudiant));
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
