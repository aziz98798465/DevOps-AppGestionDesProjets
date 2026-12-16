
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe_shouldSaveEquipe() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void updateEquipe_shouldSaveEquipe() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void deleteEquipe_shouldCallRepository() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_shouldReturnEquipeWhenFound() {
        Equipe equipe = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeById_shouldReturnNullWhenNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void getAllEquipes_shouldReturnAllEquipes() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());
        when(equipeRepository.findAll()).thenReturn(equipes);

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_shouldReturnMatchingEquipes() {
        List<Equipe> equipes = List.of(new Equipe());
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(equipes);

        assertSame(equipes, equipeService.getEquipesByEntreprise(1L));
    }

    @Test
    void assignEquipeToEntreprise_shouldAssignAndSaveEquipe() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToEntreprise_shouldThrowWhenEquipeNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToEntreprise_shouldThrowWhenEntrepriseNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignEquipeToProjet_shouldAssignAndSaveProjet() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());
        Projet projet = new Projet();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 2L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_shouldThrowWhenEquipeNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 2L));
    }

    @Test
    void assignEquipeToProjet_shouldThrowWhenProjetNotFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> equipeService.assignEquipeToProjet(1L, 2L));
    }
}
