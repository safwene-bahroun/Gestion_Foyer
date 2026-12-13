package tn.esprit.gestion_foyer.Controllers;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_foyer.Entities.Reservation;
import tn.esprit.gestion_foyer.Services.IReservationService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final IReservationService service;

    public ReservationController(IReservationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Reservation> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> findById(@PathVariable String id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(reservation));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable String id, @RequestBody Reservation reservation) {
        return ResponseEntity.of(service.update(id, reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        return service.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PostMapping("/ajouter/{idBloc}/{cinEtudiant}")
    public ResponseEntity<Reservation> ajouterReservation(
            @PathVariable Long idBloc,
            @PathVariable Long cinEtudiant) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.ajouterReservation(idBloc, cinEtudiant));
    }

    @PutMapping("/annuler/{cinEtudiant}")
    public ResponseEntity<Reservation> annulerReservation(@PathVariable Long cinEtudiant) {
        return ResponseEntity.ok(service.annulerReservation(cinEtudiant));
    }

    @GetMapping("/par-annee-et-universite/{anneeUniversite}/{nomUniversite}")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @PathVariable String nomUniversite) {
        return service.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ProblemDetail handleEntityNotFound(EntityNotFoundException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail handleIllegalState(IllegalStateException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());
    }
}
