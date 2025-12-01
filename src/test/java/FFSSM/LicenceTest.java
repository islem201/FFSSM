package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Tests pour la classe Licence")
public class LicenceTest {

    private Plongeur plongeur;
    private Club club;
    private DiplomeDeMoniteur president;
    private Licence licence;

    @BeforeEach
    void setUp() {
        president = new DiplomeDeMoniteur(new Plongeur("President"), 1001);
        club = new Club(president, "Club Test");
        plongeur = new Plongeur("Dupont", GroupeSanguin.APLUS);
        licence = new Licence(plongeur, "L001", LocalDate.of(2024, 1, 1), club);
    }

    @Test
    @DisplayName("Licence valide à la date de délivrance")
    void testLicenceValideALaDateDeDelivrance() {
        assertTrue(licence.estValide(LocalDate.of(2024, 1, 1)));
    }

    @Test
    @DisplayName("Licence valide 6 mois après délivrance")
    void testLicenceValide6MoisApres() {
        assertTrue(licence.estValide(LocalDate.of(2024, 7, 1)));
    }

    @Test
    @DisplayName("Licence valide juste avant expiration")
    void testLicenceValideJusteAvantExpiration() {
        assertTrue(licence.estValide(LocalDate.of(2024, 12, 31)));
    }

    @Test
    @DisplayName("Licence expirée après 1 an")
    void testLicenceExpireeApres1An() {
        assertFalse(licence.estValide(LocalDate.of(2025, 1, 1)));
    }

    @Test
    @DisplayName("Licence non valide avant délivrance")
    void testLicenceNonValideAvantDelivrance() {
        assertFalse(licence.estValide(LocalDate.of(2023, 12, 31)));
    }

    @Test
    @DisplayName("Licence avec date null")
    void testLicenceAvecDateNull() {
        assertFalse(licence.estValide(null));
    }

    @Test
    @DisplayName("Licence avec date de délivrance null")
    void testLicenceAvecDateDelivranceNull() {
        Licence licenceNull = new Licence(plongeur, "L002", null, club);
        assertFalse(licenceNull.estValide(LocalDate.of(2024, 1, 1)));
    }

    @Test
    @DisplayName("Licence valide limite: jour avant expiration")
    void testLicenceValideLimiteJourAvantExpiration() {
        // Délivrance: 2024-01-01, Expiration: 2024-12-31
        assertTrue(licence.estValide(LocalDate.of(2024, 12, 31)));
        // Jour après expiration
        assertFalse(licence.estValide(LocalDate.of(2025, 1, 1)));
    }
}
