package tn.esprit.gestion_foyer.Services;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Foyer;
import tn.esprit.gestion_foyer.Entities.Universite;
import tn.esprit.gestion_foyer.Repositories.FoyerRepository;
import tn.esprit.gestion_foyer.Repositories.UniversiteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FoyerServiceImpl implements IFoyerService {
    private final FoyerRepository repository;
    private final UniversiteRepository universiteRepository;

    public FoyerServiceImpl(FoyerRepository repository, UniversiteRepository universiteRepository) {
        this.repository = repository;
        this.universiteRepository = universiteRepository;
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
        return repository.findById(id).map(existing -> {
            existing.setNomFoyer(foyer.getNomFoyer());
            existing.setCapaciteFoyer(foyer.getCapaciteFoyer());
            return repository.save(existing);
        });
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        Optional<Foyer> result = repository.findById(id);
        if (result.isEmpty()) {
            return false;
        }

        Foyer foyer = result.get();
        Universite universite = foyer.getUniverite();
        if (universite != null) {
            universite.setFoyer(null);
            foyer.setUniverite(null);
            universiteRepository.save(universite);
        }
        repository.delete(foyer);
        return true;
    }
@Override
@Transactional
    public Foyer ajouterFoyerEtAffecterAUniversite(long idUniversite, Foyer foyer) {
        Universite universite = universiteRepository.findById(idUniversite).orElseThrow(()-> new IllegalArgumentException("Universite introuvable avec l'ID"+idUniversite));

     if(universite.getFoyer()!=null){
         throw new IllegalStateException("universite avec l'ID"+idUniversite+"est deja a un foyer");
     }
if(foyer.getBlocs()!=null){
    foyer.getBlocs().forEach(bloc->bloc.setFoyer(foyer));
}
Foyer savedFoyer = repository.save(foyer);
universite.setFoyer(savedFoyer);
return savedFoyer;

    }

}
