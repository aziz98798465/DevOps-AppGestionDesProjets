
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet_shouldReturnSavedProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet_shouldReturnUpdatedProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_shouldCallRepository() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_shouldReturnProjetWhenFound() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertSame(projet, result);
    }

    @Test
    void getProjetById_shouldReturnNullWhenNotFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(1L);

        assertNull(result);
    }

    @Test
    void getAllProjets_shouldReturnAllProjets() {
        List<Projet> projets = List.of(new Projet(), new Projet());
        when(projetRepository.findAll()).thenReturn(projets);

        List<Projet> result = projetService.getAllProjets();

        assertEquals(2, result.size());
        assertSame(projets, result);
    }
}
