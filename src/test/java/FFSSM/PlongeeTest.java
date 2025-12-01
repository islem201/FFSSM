package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Tests pour la classe Plongee")
public class PlongeeTest {

    private Site site;
    private DiplomeDeMoniteur chefDePalanquee;
    private Plongeur plongeur1, plongeur2;
    private Club club;
    private Licence licence1, licence2;
    private Plongee plongee;
    private LocalDate dateActuelle;

    @BeforeEach
    void setUp() {
        dateActuelle = LocalDate.of(2024, 6, 15);
        
        // Création du club avec un président
        DiplomeDeMoniteur president = new DiplomeDeMoniteur(new Plongeur("President"), 1001);
        club = new Club(president, "Club Test");
        
        // Création du chef de palanquée
        Plongeur chefPlongeur = new Plongeur("Chef", GroupeSanguin.OPLUS);
        chefDePalanquee = new DiplomeDeMoniteur(chefPlongeur, 1002);
        
        // Création des plongeurs
        plongeur1 = new Plongeur("Plongeur1", GroupeSanguin.APLUS);
        plongeur2 = new Plongeur("Plongeur2", GroupeSanguin.BMOINS);
        
        // Création des licences valides
        licence1 = new Licence(plongeur1, "L001", LocalDate.of(2024, 1, 1), club);
        licence2 = new Licence(plongeur2, "L002", LocalDate.of(2024, 3, 1), club);
        
        // Création du site
        site = new Site("Site Test", "Plongée en lac");
        
        // Création de la plongée
        plongee = new Plongee(site, chefDePalanquee, dateActuelle, 40, 60);
    }

    @Test
    @DisplayName("Plongée sans participants est conforme")
    void testPlongeeSansParticipantsEstConforme() {
        assertTrue(plongee.estConforme());
    }

    @Test
    @DisplayName("Plongée avec participant valide est conforme")
    void testPlongeeAvecParticipantValideEstConforme() {
        plongee.ajouteParticipant(licence1);
        assertTrue(plongee.estConforme());
    }

    @Test
    @DisplayName("Plongée avec participants valides est conforme")
    void testPlongeeAvecParticipantsValidesEstConforme() {
        plongee.ajouteParticipant(licence1);
        plongee.ajouteParticipant(licence2);
        assertTrue(plongee.estConforme());
    }

    @Test
    @DisplayName("Plongée avec licence expirée n'est pas conforme")
    void testPlongeeAvecLicenceExpireeNonConforme() {
        // Licence expirée avant la plongée
        Licence licenceExpiree = new Licence(plongeur1, "L003", LocalDate.of(2023, 1, 1), club);
        plongee.ajouteParticipant(licenceExpiree);
        assertFalse(plongee.estConforme());
    }

    @Test
    @DisplayName("Plongée avec un participant invalide et un valide n'est pas conforme")
    void testPlongeeAvecMixteNonConforme() {
        Licence licenceExpiree = new Licence(plongeur1, "L003", LocalDate.of(2023, 1, 1), club);
        plongee.ajouteParticipant(licenceExpiree);
        plongee.ajouteParticipant(licence2);
        assertFalse(plongee.estConforme());
    }

    @Test
    @DisplayName("Ajouter un participant null ne crée pas d'erreur")
    void testAjouterParticipantNull() {
        assertDoesNotThrow(() -> plongee.ajouteParticipant(null));
    }

    @Test
    @DisplayName("Nombre de participants correct après ajout")
    void testNombreDeParticipantsCorrect() {
        plongee.ajouteParticipant(licence1);
        plongee.ajouteParticipant(licence2);
        assertEquals(2, plongee.getParticipants().size());
    }

    @Test
    @DisplayName("Plongée avec licence juste avant expiration est conforme")
    void testPlongeeAvecLicenceJusteAvantExpiration() {
        // Licence délivrée le 1er janvier 2024, expiration 31 décembre 2024
        Licence licenceJusteAvant = new Licence(plongeur1, "L004", LocalDate.of(2024, 1, 1), club);
        Plongee plongeeJusteAvant = new Plongee(site, chefDePalanquee, LocalDate.of(2024, 12, 31), 40, 60);
        plongeeJusteAvant.ajouteParticipant(licenceJusteAvant);
        assertTrue(plongeeJusteAvant.estConforme());
    }

    @Test
    @DisplayName("Plongée avec licence expirée juste après est non conforme")
    void testPlongeeAvecLicenceExpireeJusteApres() {
        // Licence délivrée le 1er janvier 2024, expiration 1er janvier 2025
        Licence licenceExpireesJusteApres = new Licence(plongeur1, "L005", LocalDate.of(2024, 1, 1), club);
        Plongee plongeeJusteApres = new Plongee(site, chefDePalanquee, LocalDate.of(2025, 1, 1), 40, 60);
        plongeeJusteApres.ajouteParticipant(licenceExpireesJusteApres);
        assertFalse(plongeeJusteApres.estConforme());
    }
}
