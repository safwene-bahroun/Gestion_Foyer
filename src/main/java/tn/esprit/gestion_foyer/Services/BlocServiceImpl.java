package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Bloc;
import tn.esprit.gestion_foyer.Repositories.BlocRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BlocServiceImpl implements IBlocService {
    private final BlocRepository blocRepository;

    public BlocServiceImpl(BlocRepository blocRepository) {
        this.blocRepository = blocRepository;
    }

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
}
