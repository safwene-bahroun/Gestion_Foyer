package tn.esprit.gestion_foyer.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_foyer.Entities.Foyer;
import tn.esprit.gestion_foyer.Services.IFoyerService;

import java.util.List;

@RestController
@RequestMapping("/api/foyers")
public class FoyerController {
    private final IFoyerService service;

    public FoyerController(IFoyerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Foyer> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Foyer> findById(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Foyer> create(@RequestBody Foyer foyer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(foyer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Foyer> update(@PathVariable Long id, @RequestBody Foyer foyer) {
        return ResponseEntity.of(service.update(id, foyer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PostMapping("/add-foyer-to-universite/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(@PathVariable("idUniversite") long idUniversite, @RequestBody Foyer foyer) {

        return service.ajouterFoyerEtAffecterAUniversite(idUniversite, foyer);

    }
}
