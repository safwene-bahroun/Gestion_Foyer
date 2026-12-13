package tn.esprit.gestion_foyer.Services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.esprit.gestion_foyer.Entities.Bloc;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Entities.Etudiant;
import tn.esprit.gestion_foyer.Entities.Reservation;
import tn.esprit.gestion_foyer.Entities.TypeChambre;
import tn.esprit.gestion_foyer.Repositories.BlocRepository;
import tn.esprit.gestion_foyer.Repositories.ChambreRepository;
import tn.esprit.gestion_foyer.Repositories.EtudiantRepository;
import tn.esprit.gestion_foyer.Repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class ReservationServiceImpl implements IReservationService {
    private final ReservationRepository repository;
    private final BlocRepository blocRepository;
    private final EtudiantRepository etudiantRepository;
    private final ChambreRepository chambreRepository;

    public ReservationServiceImpl(
            ReservationRepository repository,
            BlocRepository blocRepository,
            EtudiantRepository etudiantRepository,
            ChambreRepository chambreRepository) {
        this.repository = repository;
        this.blocRepository = blocRepository;
        this.etudiantRepository = etudiantRepository;
        this.chambreRepository = chambreRepository;
    }

    @Override
    public Reservation create(Reservation reservation) {
        reservation.setIdReservation(UUID.randomUUID().toString());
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

    @Override
    @Transactional
    public Reservation ajouterReservation(Long idBloc, Long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable avec l'id : " + idBloc));

        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable avec le CIN : " + cinEtudiant));

        if (bloc.getChambres() == null || bloc.getChambres().isEmpty()) {
            throw new IllegalStateException("Aucune chambre dans le bloc : " + idBloc);
        }

        Chambre chambreDisponible = bloc.getChambres().stream()
                .sorted(Comparator.comparing(Chambre::getIdChambre))
                .filter(chambre -> getNombrePlacesOccupees(chambre) < getCapaciteMax(chambre.getTypeChambre()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Aucune chambre disponible dans le bloc : " + idBloc));

        int anneeUniversitaire = LocalDate.now().getYear();
        String numReservation = chambreDisponible.getNumeroChambre()
                + "-" + bloc.getNomBloc()
                + "-" + anneeUniversitaire;

        Optional<Reservation> existingOpt = repository.findById(numReservation);
        Reservation reservation;
        if (existingOpt.isPresent() && existingOpt.get().isEstValide()) {
            reservation = existingOpt.get();
            if (reservation.getEtudiants() == null) {
                reservation.setEtudiants(new HashSet<>());
            }
            reservation.getEtudiants().add(etudiant);
            reservation = repository.save(reservation);
        } else {
            reservation = new Reservation();
            reservation.setIdReservation(numReservation);
            reservation.setAnneUniversite(new Date());
            reservation.setEstValide(true);
            Set<Etudiant> etudiants = new HashSet<>();
            etudiants.add(etudiant);
            reservation.setEtudiants(etudiants);
            reservation = repository.save(reservation);

            if (chambreDisponible.getReservations() == null) {
                chambreDisponible.setReservations(new HashSet<>());
            }
            chambreDisponible.getReservations().add(reservation);
            chambreRepository.save(chambreDisponible);
        }

        return reservation;
    }

    @Override
    @Transactional
    public Reservation annulerReservation(Long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable avec le CIN : " + cinEtudiant));

        List<Reservation> reservationsValides = repository.findByEtudiantsCinAndEstValideTrue(cinEtudiant);
        if (reservationsValides.isEmpty()) {
            throw new EntityNotFoundException("Aucune réservation valide trouvée pour le CIN : " + cinEtudiant);
        }

        Reservation reservation = reservationsValides.get(0);
        reservation.setEstValide(false);
        if (reservation.getEtudiants() != null) {
            reservation.getEtudiants().removeIf(e -> e.getCin().equals(cinEtudiant));
        }
        if (etudiant.getReservations() != null) {
            etudiant.getReservations().removeIf(r -> r.getIdReservation().equals(reservation.getIdReservation()));
        }

        chambreRepository.findByReservationsIdReservation(reservation.getIdReservation())
                .ifPresent(chambre -> {
                    chambre.getReservations().removeIf(r -> r.getIdReservation().equals(reservation.getIdReservation()));
                    chambreRepository.save(chambre);
                });

        return repository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(anneeUniversite);
        int year = cal.get(Calendar.YEAR);

        cal.set(year, Calendar.JANUARY, 1, 0, 0, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date dateDebut = cal.getTime();

        cal.set(year, Calendar.DECEMBER, 31, 23, 59, 59);
        cal.set(Calendar.MILLISECOND, 999);
        Date dateFin = cal.getTime();

        return repository.findByAnneeUniversitaireAndNomUniversite(dateDebut, dateFin, nomUniversite);
    }

    private int getCapaciteMax(TypeChambre typeChambre) {
        if (typeChambre == null) {
            return 0;
        }
        return switch (typeChambre) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };
    }

    private int getNombrePlacesOccupees(Chambre chambre) {
        if (chambre.getReservations() == null) {
            return 0;
        }
        return chambre.getReservations().stream()
                .filter(Reservation::isEstValide)
                .mapToInt(r -> r.getEtudiants() == null || r.getEtudiants().isEmpty() ? 1 : r.getEtudiants().size())
                .sum();
    }
}
