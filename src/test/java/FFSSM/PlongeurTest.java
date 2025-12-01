package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Tests pour la classe Plongeur")
public class PlongeurTest {

    private Plongeur plongeur;

    @BeforeEach
    void setUp() {
        plongeur = new Plongeur("Dupont", GroupeSanguin.APLUS);
    }

    @Test
    @DisplayName("Plongeur créé avec succès")
    void testPlongeurCreation() {
        assertNotNull(plongeur);
        assertEquals("Dupont", plongeur.getNom());
        assertEquals(GroupeSanguin.APLUS, plongeur.getGroupe());
    }

    @Test
    @DisplayName("Plongeur sans groupe sanguin")
    void testPlongeurSansGroupe() {
        Plongeur plongeurSansGroupe = new Plongeur("Martin");
        assertNotNull(plongeurSansGroupe);
        assertEquals("Martin", plongeurSansGroupe.getNom());
        assertNull(plongeurSansGroupe.getGroupe());
    }

    @Test
    @DisplayName("Modifier le groupe sanguin du plongeur")
    void testModifierGroupe() {
        plongeur.setGroupe(GroupeSanguin.BMOINS);
        assertEquals(GroupeSanguin.BMOINS, plongeur.getGroupe());
    }

    @Test
    @DisplayName("Ajouter des licences au plongeur")
    void testAjouterLicences() {
        DiplomeDeMoniteur president = new DiplomeDeMoniteur(new Plongeur("President"), 1001);
        Club club = new Club(president, "Club Test");
        
        Licence licence1 = new Licence(plongeur, "L001", LocalDate.of(2024, 1, 1), club);
        Licence licence2 = new Licence(plongeur, "L002", LocalDate.of(2024, 3, 1), club);
        
        plongeur.addLicence(licence1);
        plongeur.addLicence(licence2);
        
        assertEquals(2, plongeur.getLicences().size());
    }

    @Test
    @DisplayName("Plongeur sans licences")
    void testPlongeurSansLicences() {
        assertEquals(0, plongeur.getLicences().size());
    }

    @Test
    @DisplayName("Récupérer les licences du plongeur")
    void testRecupererLicences() {
        DiplomeDeMoniteur president = new DiplomeDeMoniteur(new Plongeur("President"), 1001);
        Club club = new Club(president, "Club Test");
        
        Licence licence = new Licence(plongeur, "L001", LocalDate.of(2024, 1, 1), club);
        plongeur.addLicence(licence);
        
        assertTrue(plongeur.getLicences().contains(licence));
    }

    @Test
    @DisplayName("Modifier le prénom du plongeur")
    void testModifierPrenom() {
        plongeur.setPrenom("Jean");
        assertEquals("Jean", plongeur.getPrenom());
    }

    @Test
    @DisplayName("Modifier l'adresse du plongeur")
    void testModifierAdresse() {
        plongeur.setAdresse("123 Rue de la Plage");
        assertEquals("123 Rue de la Plage", plongeur.getAdresse());
    }

    @Test
    @DisplayName("Modifier le téléphone du plongeur")
    void testModifierTelephone() {
        plongeur.setTelephone("06-12-34-56-78");
        assertEquals("06-12-34-56-78", plongeur.getTelephone());
    }

    @Test
    @DisplayName("Modifier la date de naissance du plongeur")
    void testModifierNaissance() {
        LocalDate naissance = LocalDate.of(1990, 5, 15);
        plongeur.setNaissance(naissance);
        assertEquals(naissance, plongeur.getNaissance());
    }

    @Test
    @DisplayName("Modifier le numéro INSEE du plongeur")
    void testModifierNumeroINSEE() {
        plongeur.setNumeroINSEE("123456789012345");
        assertEquals("123456789012345", plongeur.getNumeroINSEE());
    }

    @Test
    @DisplayName("Plongeur hérite de Personne")
    void testPlongeurHeriteDePersonne() {
        assertTrue(plongeur instanceof Personne);
    }

    @Test
    @DisplayName("Tous les groupes sanguins sont disponibles")
    void testGroupesSanguins() {
        assertNotNull(GroupeSanguin.APLUS);
        assertNotNull(GroupeSanguin.AMOINS);
        assertNotNull(GroupeSanguin.BPLUS);
        assertNotNull(GroupeSanguin.BMOINS);
        assertNotNull(GroupeSanguin.OPLUS);
        assertNotNull(GroupeSanguin.OMOINS);
        assertNotNull(GroupeSanguin.ABPLUS);
        assertNotNull(GroupeSanguin.ABMOINS);
    }
}
