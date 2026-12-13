package tn.esprit.gestion_foyer.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestion_foyer.Entities.Bloc;
import tn.esprit.gestion_foyer.Services.IBlocService;

import java.util.List;
@Tag(name="Gestion Bloc")
@RestController
@RequestMapping("/api/blocs")
public class BlocController {
    private final IBlocService service;

    public BlocController(IBlocService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(description ="récupérer toutes les blocs de la base de données")
    public List<Bloc> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bloc> findById(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Bloc> create(@RequestBody(required = false) Bloc bloc,
                                      @RequestParam(value = "nomBloc", required = false) String nomBloc,
                                      @RequestParam(value = "capaciteBloc", required = false) Long capaciteBloc) {
        if (bloc == null) {
            bloc = new Bloc();
        }
        if (nomBloc != null) {
            bloc.setNomBloc(nomBloc);
        }
        if (capaciteBloc != null) {
            bloc.setCapaciteBloc(capaciteBloc);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(bloc));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bloc> update(@PathVariable Long id,
                                      @RequestBody(required = false) Bloc bloc,
                                      @RequestParam(value = "nomBloc", required = false) String nomBloc,
                                      @RequestParam(value = "capaciteBloc", required = false) Long capaciteBloc) {
        if (bloc == null) {
            bloc = new Bloc();
        }
        if (nomBloc != null) {
            bloc.setNomBloc(nomBloc);
        }
        if (capaciteBloc != null) {
            bloc.setCapaciteBloc(capaciteBloc);
        }

        return ResponseEntity.of(service.update(id, bloc));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }



    @PostMapping("/affecte-chambre-a-bloc/{blocID}")
    public ResponseEntity<Bloc> affecterChambresABloc(
            @PathVariable("blocID") Long idBloc,
            @RequestBody List<Long> numeroChambres) {

        Bloc bloc = service.affecterChambresABloc(numeroChambres, idBloc);

        return ResponseEntity.ok(bloc);
    }
}
