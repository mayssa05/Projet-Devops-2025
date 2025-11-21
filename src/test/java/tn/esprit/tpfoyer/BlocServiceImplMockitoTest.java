package tn.esprit.tpfoyer;


import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tpfoyer.entity.Bloc;
import tn.esprit.tpfoyer.repository.BlocRepository;
import tn.esprit.tpfoyer.service.BlocServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Slf4j
@ExtendWith(MockitoExtension.class) // Utilisation de Mockito
class BlocServiceImplMockitoTest {

    @Mock
    private BlocRepository blocRepository; // Mock du repository

    @InjectMocks
    private BlocServiceImpl blocService; // Injection du mock dans le service

    @Test
    void testAddBloc() {
        // GIVEN
        Bloc bloc = new Bloc();
        bloc.setNomBloc("Bloc D");
        bloc.setCapaciteBloc(100L);

        // WHEN
        when(blocRepository.save(any(Bloc.class))).thenReturn(bloc);
        Bloc savedBloc = blocService.addBloc(bloc);

        // THEN
        assertNotNull(savedBloc);
        assertEquals("Bloc D", savedBloc.getNomBloc());
        assertEquals(100L, savedBloc.getCapaciteBloc());

        verify(blocRepository, times(1)).save(any(Bloc.class)); // Vérifie l'appel à save()
    }

    @Test
    void testRetrieveBloc() {
        // GIVEN
        Bloc bloc = new Bloc();
        bloc.setNomBloc("Bloc E");
        bloc.setCapaciteBloc(200L);
        bloc.setIdBloc(1L);

        // WHEN
        when(blocRepository.findById(1L)).thenReturn(Optional.of(bloc));
        Bloc retrievedBloc = blocService.retrieveBloc(1L);

        // THEN
        assertNotNull(retrievedBloc);
        assertEquals("Bloc E", retrievedBloc.getNomBloc());
        assertEquals(200L, retrievedBloc.getCapaciteBloc());
        assertEquals(1L, retrievedBloc.getIdBloc());

        verify(blocRepository, times(1)).findById(1L);
    }

    @Test
    void testRetrieveBlocNotFound() {
        // GIVEN : Bloc avec l'ID 2 n'est pas trouvé
        when(blocRepository.findById(2L)).thenReturn(Optional.empty());

        // WHEN & THEN : On vérifie que l'exception est lancée avec le bon message
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> blocService.retrieveBloc(2L));
        assertEquals("Bloc non trouvé", exception.getMessage());

        // Verify que la méthode findById a bien été appelée une fois
        verify(blocRepository, times(1)).findById(2L);
    }

    @Test
    void testRemoveBloc() {
        // GIVEN
        Long blocId = 3L;

        // WHEN
        doNothing().when(blocRepository).deleteById(blocId);
        blocService.removeBloc(blocId);

        // THEN
        verify(blocRepository, times(1)).deleteById(blocId);
    }
}
