package FFSSM;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Tests d'intégration FFSSM")
public class IntegrationTest {

    private Club clubPrincipal;
    private Club clubSecondaire;
    private Plongeur moniteur1, moniteur2;
    private Plongeur plongeur1, plongeur2, plongeur3;
    private DiplomeDeMoniteur diplomeMoniteur1, diplomeMoniteur2;
    private Site siteLagon, siteFalaise;

    @BeforeEach
    void setUp() {
        // Création des moniteurs et diplômes
        moniteur1 = new Plongeur("Dupont", GroupeSanguin.APLUS);
        moniteur2 = new Plongeur("Martin", GroupeSanguin.BMOINS);
        diplomeMoniteur1 = new DiplomeDeMoniteur(moniteur1, 5001);
        diplomeMoniteur2 = new DiplomeDeMoniteur(moniteur2, 5002);
        
        // Création des clubs
        clubPrincipal = new Club(diplomeMoniteur1, "Club Principal");
        clubSecondaire = new Club(diplomeMoniteur2, "Club Secondaire");
        
        // Création des plongeurs
        plongeur1 = new Plongeur("Plongeur1", GroupeSanguin.OPLUS);
        plongeur2 = new Plongeur("Plongeur2", GroupeSanguin.ABMOINS);
        plongeur3 = new Plongeur("Plongeur3", GroupeSanguin.BPLUS);
        
        // Création des sites
        siteLagon = new Site("Lagon Bleu", "Lagon tropical avec eau claire");
        siteFalaise = new Site("Falaise", "Plongée en falaise");
    }

    @Test
    @DisplayName("Scénario 1: Embauche d'un moniteur et plongée conforme")
    void testScenario1EmbaucheEtPlongeeConforme() {
        // Embauche du moniteur2 au club principal
        diplomeMoniteur2.nouvelleEmbauche(clubPrincipal, LocalDate.of(2024, 1, 1));
        
        // Vérification de l'employeur
        assertEquals(clubPrincipal, diplomeMoniteur2.employeurActuel());
        
        // Création d'une licence valide
        Licence licence = new Licence(plongeur1, "L001", LocalDate.of(2024, 1, 1), clubPrincipal);
        plongeur1.addLicence(licence);
        
        // Création et organisation d'une plongée
        Plongee plongee = new Plongee(siteLagon, diplomeMoniteur2, LocalDate.of(2024, 6, 15), 30, 60);
        plongee.ajouteParticipant(licence);
        clubPrincipal.organisePlongee(plongee);
        
        // Vérifications
        assertTrue(plongee.estConforme());
        assertTrue(clubPrincipal.plongeesNonConformes().isEmpty());
    }

    @Test
    @DisplayName("Scénario 2: Plongée non conforme due à licence expirée")
    void testScenario2PlongeeNonConformeLicenceExpiree() {
        // Licence expirée
        Licence licenceExpiree = new Licence(plongeur1, "L002", LocalDate.of(2023, 1, 1), clubPrincipal);
        plongeur1.addLicence(licenceExpiree);
        
        // Plongée après expiration
        Plongee plongee = new Plongee(siteFalaise, diplomeMoniteur1, LocalDate.of(2024, 6, 15), 40, 75);
        plongee.ajouteParticipant(licenceExpiree);
        clubPrincipal.organisePlongee(plongee);
        
        // Vérifications
        assertFalse(plongee.estConforme());
        assertTrue(clubPrincipal.plongeesNonConformes().contains(plongee));
    }

    @Test
    @DisplayName("Scénario 3: Changement d'employeur pour un moniteur")
    void testScenario3ChangementEmployeur() {
        // Première embauche
        diplomeMoniteur2.nouvelleEmbauche(clubPrincipal, LocalDate.of(2024, 1, 1));
        assertEquals(clubPrincipal, diplomeMoniteur2.employeurActuel());
        
        // Changement d'employeur
        diplomeMoniteur2.nouvelleEmbauche(clubSecondaire, LocalDate.of(2024, 6, 1));
        assertEquals(clubSecondaire, diplomeMoniteur2.employeurActuel());
        
        // Historique
        assertEquals(2, diplomeMoniteur2.emplois().size());
        
        // Vérification que la première embauche a une date de fin
        assertEquals(LocalDate.of(2024, 6, 1), diplomeMoniteur2.emplois().get(0).getFin());
    }

    @Test
    @DisplayName("Scénario 4: Plongée avec plusieurs participants mixtes")
    void testScenario4PlongeePlusieursParticipantsMixtes() {
        // Création de licences (une valide, une expirée)
        Licence licenceValide = new Licence(plongeur1, "L003", LocalDate.of(2024, 1, 1), clubPrincipal);
        Licence licenceExpiree = new Licence(plongeur2, "L004", LocalDate.of(2023, 1, 1), clubPrincipal);
        
        plongeur1.addLicence(licenceValide);
        plongeur2.addLicence(licenceExpiree);
        
        // Plongée avec participants mixtes
        Plongee plongee = new Plongee(siteLagon, diplomeMoniteur1, LocalDate.of(2024, 3, 15), 25, 50);
        plongee.ajouteParticipant(licenceValide);
        plongee.ajouteParticipant(licenceExpiree);
        
        clubPrincipal.organisePlongee(plongee);
        
        // Vérifications
        assertFalse(plongee.estConforme());
        assertTrue(clubPrincipal.plongeesNonConformes().contains(plongee));
        assertEquals(1, clubPrincipal.plongeesNonConformes().size());
    }

    @Test
    @DisplayName("Scénario 5: Gestion complète du club avec multiples plongées")
    void testScenario5GestionCompleteClub() {
        // Création de licences
        Licence licence1 = new Licence(plongeur1, "L005", LocalDate.of(2024, 1, 1), clubPrincipal);
        Licence licence2 = new Licence(plongeur2, "L006", LocalDate.of(2024, 2, 1), clubPrincipal);
        Licence licence3 = new Licence(plongeur3, "L007", LocalDate.of(2023, 1, 1), clubPrincipal); // Expirée depuis 2024-01-01
        
        // Création de plongées
        Plongee plongee1 = new Plongee(siteLagon, diplomeMoniteur1, LocalDate.of(2024, 3, 1), 30, 60);
        plongee1.ajouteParticipant(licence1);
        plongee1.ajouteParticipant(licence2);
        
        Plongee plongee2 = new Plongee(siteFalaise, diplomeMoniteur1, LocalDate.of(2024, 4, 1), 40, 75);
        plongee2.ajouteParticipant(licence1);
        plongee2.ajouteParticipant(licence3); // Licence expirée
        
        Plongee plongee3 = new Plongee(siteLagon, diplomeMoniteur1, LocalDate.of(2024, 5, 1), 25, 45);
        plongee3.ajouteParticipant(licence1);
        
        clubPrincipal.organisePlongee(plongee1);
        clubPrincipal.organisePlongee(plongee2);
        clubPrincipal.organisePlongee(plongee3);
        
        // Vérifications
        assertEquals(3, clubPrincipal.getPlongees().size());
        Set<Plongee> nonConformes = clubPrincipal.plongeesNonConformes();
        assertEquals(1, nonConformes.size());
        assertTrue(nonConformes.contains(plongee2));
    }

    @Test
    @DisplayName("Scénario 6: Plongeur avec multiples licences dans différents clubs")
    void testScenario6PlongeurMultiplesLicences() {
        // Un plongeur avec licences dans plusieurs clubs
        Licence licenceClub1 = new Licence(plongeur1, "L008", LocalDate.of(2024, 1, 1), clubPrincipal);
        Licence licenceClub2 = new Licence(plongeur1, "L009", LocalDate.of(2024, 1, 15), clubSecondaire);
        
        plongeur1.addLicence(licenceClub1);
        plongeur1.addLicence(licenceClub2);
        
        assertEquals(2, plongeur1.getLicences().size());
        assertTrue(plongeur1.getLicences().contains(licenceClub1));
        assertTrue(plongeur1.getLicences().contains(licenceClub2));
    }

    @Test
    @DisplayName("Scénario 7: Limite de validité des licences (juste avant expiration)")
    void testScenario7LimiteValiditeLicences() {
        // Licence délivrée le 1er janvier 2024
        Licence licence = new Licence(plongeur1, "L010", LocalDate.of(2024, 1, 1), clubPrincipal);
        
        // Plongée le dernier jour de validité (31 décembre 2024)
        Plongee plongeeLastDay = new Plongee(siteLagon, diplomeMoniteur1, LocalDate.of(2024, 12, 31), 30, 60);
        plongeeLastDay.ajouteParticipant(licence);
        
        assertTrue(plongeeLastDay.estConforme());
        
        // Plongée après expiration (1er janvier 2025)
        Plongee plongeeAfter = new Plongee(siteLagon, diplomeMoniteur1, LocalDate.of(2025, 1, 1), 30, 60);
        plongeeAfter.ajouteParticipant(licence);
        
        assertFalse(plongeeAfter.estConforme());
    }
}
