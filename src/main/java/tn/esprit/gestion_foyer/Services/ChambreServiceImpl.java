package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Entities.TypeChambre;
import tn.esprit.gestion_foyer.Repositories.ChambreRepository;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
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

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        int currentYear = LocalDate.now().getYear();
        Calendar cal = Calendar.getInstance();

        cal.set(currentYear, Calendar.JANUARY, 1, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date dateDebut = cal.getTime();

        cal.set(currentYear, Calendar.DECEMBER, 31, 23, 59, 59);
        cal.set(Calendar.MILLISECOND, 999);
        Date dateFin = cal.getTime();

        return repository.findChambresNonReserveesParNomUniversiteEtTypeChambre(
                nomUniversite, type, dateDebut, dateFin);
    }
}
