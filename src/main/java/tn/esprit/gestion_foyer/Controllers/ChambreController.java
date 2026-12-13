package tn.esprit.gestion_foyer.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_foyer.Entities.Chambre;
import tn.esprit.gestion_foyer.Entities.TypeChambre;
import tn.esprit.gestion_foyer.Services.IChambreService;

import java.util.List;

@RestController
@RequestMapping("/api/chambres")
public class ChambreController {
    private final IChambreService service;

    public ChambreController(IChambreService service) {
        this.service = service;
    }

    @GetMapping
    public List<Chambre> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chambre> findById(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Chambre> create(@RequestBody Chambre chambre) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(chambre));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chambre> update(@PathVariable Long id, @RequestBody Chambre chambre) {
        return ResponseEntity.of(service.update(id, chambre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/non-reservees/{nomUniversite}/{type}")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @PathVariable String nomUniversite,
            @PathVariable TypeChambre type) {
        return service.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
}
