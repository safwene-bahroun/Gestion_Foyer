
package tn.esprit.gestion_foyer.Controllers;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_foyer.Entities.Universite;
import tn.esprit.gestion_foyer.Services.IUniversiteService;

import java.util.List;

@RestController
@RequestMapping("/api/universites")
public class UniversiteController {

    private final IUniversiteService service;

    public UniversiteController(IUniversiteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Universite> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Universite> findById(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Universite> create(@RequestBody Universite universite) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(universite));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Universite> update(@PathVariable Long id, @RequestBody Universite universite) {
        return ResponseEntity.of(service.update(id, universite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteById(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // Affecter un foyer à une université
    @PutMapping("/affecter/{idFoyer}/{nomUniversite}")
    public Universite affecterFoyer(
            @PathVariable long idFoyer,
            @PathVariable String nomUniversite) {

        return service.affecterFoyerAUniversite(idFoyer, nomUniversite);
    }

    // Désaffecter un foyer d'une université
    @PutMapping("/desaffecter/{idUniversite}")
    public Universite desaffecterFoyer(@PathVariable long idUniversite) {

        return service.desaffecterFoyerAUniversite(idUniversite);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ProblemDetail handleEntityNotFound(EntityNotFoundException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ProblemDetail handleInvalidAssociation(IllegalStateException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());
    }
}
