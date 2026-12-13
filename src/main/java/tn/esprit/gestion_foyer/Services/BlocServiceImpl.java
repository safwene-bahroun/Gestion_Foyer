package tn.esprit.gestion_foyer.Services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Bloc;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Repositories.BlocRepository;
import tn.esprit.gestion_foyer.Repositories.ChambreRepository;
import java.util.* ;
import java.util.List;
import java.util.Optional;

@Service
public class BlocServiceImpl implements IBlocService {
    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;

    public BlocServiceImpl(BlocRepository blocRepository ,  ChambreRepository chambreRepository) {
        this.blocRepository = blocRepository;
        this.chambreRepository= chambreRepository ; }

    @Override
    public Bloc create(Bloc bloc) {
        if (bloc == null) {
            throw new IllegalArgumentException("Bloc cannot be null");
        }

        Bloc newBloc = new Bloc(
                null,
                bloc.getNomBloc(),
                bloc.getCapaciteBloc(),
                bloc.getFoyer(),
                bloc.getChambres()
        );
        return blocRepository.save(newBloc);
    }

    @Override
    public List<Bloc> findAll() {
        return blocRepository.findAll();
    }

    @Override
    public Optional<Bloc> findById(Long id) {
        return blocRepository.findById(id);
    }

    @Override
    public Optional<Bloc> update(Long id, Bloc bloc) {
        if (!blocRepository.existsById(id)) {
            return Optional.empty();
        }

        Bloc updatedBloc = new Bloc(
                id,
                bloc.getNomBloc(),
                bloc.getCapaciteBloc(),
                bloc.getFoyer(),
                bloc.getChambres()
        );
        return Optional.of(blocRepository.save(updatedBloc));
    }

    @Override
    public boolean deleteById(Long id) {
        if (!blocRepository.existsById(id)) {
            return false;
        }

        blocRepository.deleteById(id);
        return true;
    }
    @Override
    @Transactional
    public Bloc affecterChambresABloc(List<Long> numChambre, Long idBloc) {

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new IllegalArgumentException("Bloc introuvable avec l'id : " + idBloc));

        List<Chambre> chambres = chambreRepository.findAllByNumeroChambreIn(numChambre);

        if (chambres.size() != new LinkedHashSet<>(numChambre).size()) {
            throw new IllegalArgumentException("Une ou plusieurs chambres n'existent pas");
        }

        for (Chambre chambre : chambres) {

            if (chambre.getBloc() != null && !chambre.getBloc().equals(idBloc)) {
                throw new IllegalStateException("La chambre " + chambre.getNumeroChambre() + " est déjà affectée à un bloc");
            }

        }

        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
        }


        return bloc;


    }



}
