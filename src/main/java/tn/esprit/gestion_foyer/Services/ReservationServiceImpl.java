package tn.esprit.gestion_foyer.Services;

import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Reservation;
import tn.esprit.gestion_foyer.Repositories.ReservationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepository repository;

    public ReservationServiceImpl(ReservationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Reservation create(Reservation reservation) {
        reservation.setIdReservation(null);
        return repository.save(reservation);
    }

    @Override
    public List<Reservation> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Reservation> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Reservation> update(String id, Reservation reservation) {
        if (!repository.existsById(id)) {
            return Optional.empty();
        }

        reservation.setIdReservation(id);
        return Optional.of(repository.save(reservation));
    }

    @Override
    public boolean deleteById(String id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
