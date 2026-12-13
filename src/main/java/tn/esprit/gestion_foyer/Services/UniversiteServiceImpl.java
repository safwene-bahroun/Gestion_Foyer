package tn.esprit.gestion_foyer.Services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Foyer;
import tn.esprit.gestion_foyer.Entities.Universite;
import tn.esprit.gestion_foyer.Repositories.FoyerRepository;
import tn.esprit.gestion_foyer.Repositories.UniversiteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UniversiteServiceImpl implements IUniversiteService {
    private final UniversiteRepository repository;
    private final FoyerRepository foyerRepository;

    public UniversiteServiceImpl(UniversiteRepository repository, FoyerRepository foyerRepository) {
        this.repository = repository;
        this.foyerRepository = foyerRepository;
    }

    @Override
    public Universite create(Universite universite) {
        universite.setIdUniversite(null);
        if (universite.getFoyer() != null) {
            universite.getFoyer().setUniverite(universite);
        }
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
        return repository.findById(id).map(existing -> {
            existing.setNomUniversite(universite.getNomUniversite());
            existing.setAdresse(universite.getAdresse());
            return repository.save(existing);
        });
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        Optional<Universite> result = repository.findById(id);
        if (result.isEmpty()) {
            return false;
        }

        Universite universite = result.get();
        Foyer foyer = universite.getFoyer();
        if (foyer != null) {
            foyer.setUniverite(null);
            universite.setFoyer(null);
        }
        repository.delete(universite);
        return true;
    }

    @Transactional
    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {

        Foyer foyer = foyerRepository.findById(idFoyer).orElseThrow(
                () -> new EntityNotFoundException("Foyer Introuvable avec l'ID : " + idFoyer));

        Universite universite = repository.findByNomUniversite(nomUniversite).orElseThrow(
                () -> new EntityNotFoundException("Universite introuvable avec le nom : " + nomUniversite));

        if (foyer.getUniverite() != null) {
            throw new IllegalStateException("Foyer " + idFoyer + " a deja une université");
        }

        if (universite.getFoyer() != null) {
            throw new IllegalStateException("L'université " + nomUniversite + " a deja un foyer");
        }

        universite.setFoyer(foyer);
        foyer.setUniverite(universite);

        return universite;
    }

    @Transactional
    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {

        Universite universite = repository.findById(idUniversite).orElseThrow(
                () -> new EntityNotFoundException("Universite introuvable avec l id d 'université : " + idUniversite));

        if (universite.getFoyer() == null) {
            throw new IllegalStateException("Cette université n'a pas de foyer");
        }

        Foyer foyer = universite.getFoyer();
        universite.setFoyer(null);
        foyer.setUniverite(null);
        return universite;
    }
}
