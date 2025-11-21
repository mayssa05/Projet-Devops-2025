package tn.esprit.tpfoyer.control;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.exception.BlocAssignmentException;
import tn.esprit.tpfoyer.service.IBlocService;

import java.util.List;

@Tag(name = "Gestion Bloc")
@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocRestController {
    private final IBlocService blocService;

    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        return blocService.retrieveAllBlocs();
    }

    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long blocId) {
        return blocService.retrieveBloc(blocId);
    }

    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long blocId) {
        blocService.removeBloc(blocId);
    }

    @PutMapping("/modify-bloc")
    public Bloc modifyBloc(@RequestBody Bloc bloc) {
        return blocService.modifyBloc(bloc);
    }

    @PutMapping("/creer-affecter-foyer-to-bloc")
    public Bloc assignBlocToFoyer(@RequestBody Bloc bloc) {
        try {
            return blocService.addBlocAndFoyerAndAssign(bloc);
        } catch (Exception e) {
            throw new BlocAssignmentException("Erreur lors de l'affectation du bloc au foyer", e);
        }
    }


    @PutMapping("/affecter-foyer-to-bloc/{id-bloc}/{id-foyer}")
    public void assignBlocToFoyer(@PathVariable("id-bloc") Long idBloc, @PathVariable("id-foyer") Long idFoyer) {
        blocService.affecterBlocToFoyer(idBloc, idFoyer);
    }

    @PutMapping("/desaffecter-foyer-to-bloc/{id-bloc}")
    public void unassignBlocFromFoyer(@PathVariable("id-bloc") Long idBloc) {
        blocService.desaffecterBlocToFoyer(idBloc);
    }
}
