package tn.esprit.gestion_foyer.Services;

import tn.esprit.gestion_foyer.Entities.Reservation;

import java.util.List;
import java.util.Optional;

public interface IReservationService {
    Reservation create(Reservation reservation);

    List<Reservation> findAll();

    Optional<Reservation> findById(String id);

    Optional<Reservation> update(String id, Reservation reservation);

    boolean deleteById(String id);
}
