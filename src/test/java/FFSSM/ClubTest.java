package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Tests pour la classe Club")
public class ClubTest {

    private Club club;
    private DiplomeDeMoniteur president;
    private Site site;
    private Plongeur plongeur1, plongeur2;

    @BeforeEach
    void setUp() {
        // Création du président
        Plongeur presidentPlongeur = new Plongeur("President", GroupeSanguin.APLUS);
        president = new DiplomeDeMoniteur(presidentPlongeur, 1001);
        
        // Création du club
        club = new Club(president, "Club Principal");
        club.setAdresse("123 Rue de la Plage");
        club.setTelephone("02-12-34-56-78");
        
        // Création du site
        site = new Site("Site Lagon", "Lagon tropical");
        
        // Création des plongeurs
        plongeur1 = new Plongeur("Dupont", GroupeSanguin.BPLUS);
        plongeur2 = new Plongeur("Martin", GroupeSanguin.OMOINS);
    }

    @Test
    @DisplayName("Club créé avec succès")
    void testClubCreation() {
        assertNotNull(club);
        assertEquals("Club Principal", club.getNom());
        assertEquals(president, club.getPresident());
    }

    @Test
    @DisplayName("Club sans plongée n'a pas de plongées non conformes")
    void testClubSansPlongeesPasDeNonConformes() {
        Set<Plongee> nonConformes = club.plongeesNonConformes();
        assertTrue(nonConformes.isEmpty());
    }

    @Test
    @DisplayName("Plongée conforme n'apparaît pas dans plongeesNonConformes")
    void testPlongeeConformeNonDansNonConformes() {
        // Création d'une plongée conforme
        DiplomeDeMoniteur chefPalanquee = new DiplomeDeMoniteur(plongeur1, 1002);
        Plongee plongeeConforme = new Plongee(site, chefPalanquee, LocalDate.of(2024, 6, 15), 30, 45);
        
        Licence licence = new Licence(plongeur2, "L001", LocalDate.of(2024, 1, 1), club);
        plongeeConforme.ajouteParticipant(licence);
        
        club.organisePlongee(plongeeConforme);
        
        Set<Plongee> nonConformes = club.plongeesNonConformes();
        assertFalse(nonConformes.contains(plongeeConforme));
    }

    @Test
    @DisplayName("Plongée non conforme apparaît dans plongeesNonConformes")
    void testPlongeeNonConformeDansNonConformes() {
        // Création d'une plongée non conforme
        DiplomeDeMoniteur chefPalanquee = new DiplomeDeMoniteur(plongeur1, 1002);
        Plongee plongeeNonConforme = new Plongee(site, chefPalanquee, LocalDate.of(2024, 6, 15), 30, 45);
        
        // Ajout d'une licence expirée
        Licence licenceExpiree = new Licence(plongeur2, "L002", LocalDate.of(2023, 1, 1), club);
        plongeeNonConforme.ajouteParticipant(licenceExpiree);
        
        club.organisePlongee(plongeeNonConforme);
        
        Set<Plongee> nonConformes = club.plongeesNonConformes();
        assertTrue(nonConformes.contains(plongeeNonConforme));
    }

    @Test
    @DisplayName("Club enregistre correctement une plongée")
    void testClubEnregistrePlongee() {
        DiplomeDeMoniteur chefPalanquee = new DiplomeDeMoniteur(plongeur1, 1002);
        Plongee plongee = new Plongee(site, chefPalanquee, LocalDate.of(2024, 6, 15), 30, 45);
        
        club.organisePlongee(plongee);
        
        Set<Plongee> plongees = club.getPlongees();
        assertTrue(plongees.contains(plongee));
        assertEquals(1, plongees.size());
    }

    @Test
    @DisplayName("Club enregistre plusieurs plongées")
    void testClubEnregistrePlusieursPlongees() {
        DiplomeDeMoniteur chefPalanquee = new DiplomeDeMoniteur(plongeur1, 1002);
        
        Plongee plongee1 = new Plongee(site, chefPalanquee, LocalDate.of(2024, 6, 15), 30, 45);
        Plongee plongee2 = new Plongee(site, chefPalanquee, LocalDate.of(2024, 7, 20), 40, 60);
        
        club.organisePlongee(plongee1);
        club.organisePlongee(plongee2);
        
        Set<Plongee> plongees = club.getPlongees();
        assertEquals(2, plongees.size());
    }

    @Test
    @DisplayName("Club avec plusieurs plongées détecte les non conformes")
    void testClubPlusieursPlongees() {
        DiplomeDeMoniteur chefPalanquee = new DiplomeDeMoniteur(plongeur1, 1002);
        
        // Plongée conforme
        Plongee plongeeConforme = new Plongee(site, chefPalanquee, LocalDate.of(2024, 6, 15), 30, 45);
        Licence licenceValide = new Licence(plongeur2, "L001", LocalDate.of(2024, 1, 1), club);
        plongeeConforme.ajouteParticipant(licenceValide);
        
        // Plongée non conforme
        Plongee plongeeNonConforme = new Plongee(site, chefPalanquee, LocalDate.of(2024, 7, 20), 40, 60);
        Licence licenceExpiree = new Licence(plongeur2, "L002", LocalDate.of(2023, 1, 1), club);
        plongeeNonConforme.ajouteParticipant(licenceExpiree);
        
        club.organisePlongee(plongeeConforme);
        club.organisePlongee(plongeeNonConforme);
        
        Set<Plongee> nonConformes = club.plongeesNonConformes();
        assertEquals(1, nonConformes.size());
        assertTrue(nonConformes.contains(plongeeNonConforme));
        assertFalse(nonConformes.contains(plongeeConforme));
    }

    @Test
    @DisplayName("Enregistrer null ne génère pas d'erreur")
    void testEnregistrerNull() {
        assertDoesNotThrow(() -> club.organisePlongee(null));
        assertEquals(0, club.getPlongees().size());
    }
}
