
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_shouldSave() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void updateProjetDetaille_shouldSave() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.updateProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void deleteProjetDetaille_shouldCallRepository() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_shouldReturnWhenFound() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        assertSame(detail, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleById_shouldReturnNullWhenNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles_shouldReturnAll() {
        List<ProjetDetaille> details = List.of(
                new ProjetDetaille(), new ProjetDetaille());
        when(projetDetailleRepository.findAll()).thenReturn(details);

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnMatchingDetails() {
        List<ProjetDetaille> details = List.of(new ProjetDetaille());
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(details);

        assertSame(details, projetDetailleService.getProjetDetaillesByProjet(1L));
    }

    @Test
    void assignProjetDetailleToProjet_shouldAssignAndSave() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void assignProjetDetailleToProjet_shouldThrowWhenDetailNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> projetDetailleService.assignProjetDetailleToProjet(1L, 2L));
    }

    @Test
    void assignProjetDetailleToProjet_shouldThrowWhenProjetNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(new ProjetDetaille()));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> projetDetailleService.assignProjetDetailleToProjet(1L, 2L));
    }
}
