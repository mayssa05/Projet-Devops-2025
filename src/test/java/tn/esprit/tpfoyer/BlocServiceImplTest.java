package tn.esprit.tpfoyer;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.service.BlocServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional  // Réinitialisation automatique après chaque test
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
 class BlocServiceImplTest {

    @Autowired
    private BlocServiceImpl blocService;

    @Autowired
    private BlocRepository blocRepository;

    @Test
    void testRemoveBloc() {
        // Création et sauvegarde d'un bloc
        Bloc bloc = new Bloc();
        bloc.setNomBloc("Bloc B");
        bloc = blocRepository.save(bloc);
        blocRepository.flush(); // S'assure que les données sont persistées en BD

        assertNotNull(bloc.getIdBloc());

        // Suppression du bloc
        blocService.removeBloc(bloc.getIdBloc());
        blocRepository.flush(); // Force la synchronisation avec la BD

        // Vérifie que le bloc est bien supprimé
        assertFalse(blocRepository.findById(bloc.getIdBloc()).isPresent());
    }

    @Test
    void testModifyBloc() {
        Bloc bloc = new Bloc();
        bloc.setNomBloc("Bloc C");
        bloc = blocRepository.save(bloc);
        blocRepository.flush();

        // Modification
        bloc.setNomBloc("Bloc C Modified");
        Bloc updatedBloc = blocService.modifyBloc(bloc);
        blocRepository.flush();

        assertNotNull(updatedBloc);
        assertEquals("Bloc C Modified", updatedBloc.getNomBloc());
    }
}
