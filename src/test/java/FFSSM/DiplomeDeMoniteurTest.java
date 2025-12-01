package FFSSM;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Tests pour la classe DiplomeDeMoniteur")
public class DiplomeDeMoniteurTest {

    private DiplomeDeMoniteur diplome;
    private Plongeur plongeur;
    private Club club1, club2;

    @BeforeEach
    void setUp() {
        plongeur = new Plongeur("Moniteur Test", GroupeSanguin.APLUS);
        diplome = new DiplomeDeMoniteur(plongeur, 5001);
        
        // Création du président pour les clubs
        Plongeur presidentPlongeur1 = new Plongeur("President1", GroupeSanguin.BPLUS);
        DiplomeDeMoniteur presidentDiplome1 = new DiplomeDeMoniteur(presidentPlongeur1, 1001);
        club1 = new Club(presidentDiplome1, "Club Nord");
        
        Plongeur presidentPlongeur2 = new Plongeur("President2", GroupeSanguin.OPLUS);
        DiplomeDeMoniteur presidentDiplome2 = new DiplomeDeMoniteur(presidentPlongeur2, 1002);
        club2 = new Club(presidentDiplome2, "Club Sud");
    }

    @Test
    @DisplayName("Moniteur sans embauche n'a pas d'employeur")
    void testMoniteurSansEmbauchePassEployeur() {
        assertNull(diplome.employeurActuel());
    }

    @Test
    @DisplayName("Nouvelle embauche crée un employeur actuel")
    void testNouvelleEmbaucheCreatEmployeur() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        assertEquals(club1, diplome.employeurActuel());
    }

    @Test
    @DisplayName("Embauche terminée supprime l'employeur actuel")
    void testEmbaucheTermineeSupprimeEmployeur() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        assertEquals(club1, diplome.employeurActuel());
        
        // Embauche suivante termine la première
        diplome.nouvelleEmbauche(club2, LocalDate.of(2024, 6, 1));
        assertEquals(club2, diplome.employeurActuel());
    }

    @Test
    @DisplayName("Historique des emplois est correct")
    void testHistoriqueEmplois() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        diplome.nouvelleEmbauche(club2, LocalDate.of(2024, 6, 1));
        
        List<Embauche> emplois = diplome.emplois();
        assertEquals(2, emplois.size());
    }

    @Test
    @DisplayName("Première embauche a une date de fin lors de la deuxième")
    void testPremiereEmbaucheADateFin() {
        LocalDate debut1 = LocalDate.of(2024, 1, 1);
        LocalDate debut2 = LocalDate.of(2024, 6, 1);
        
        diplome.nouvelleEmbauche(club1, debut1);
        diplome.nouvelleEmbauche(club2, debut2);
        
        List<Embauche> emplois = diplome.emplois();
        Embauche premiere = emplois.get(0);
        
        assertEquals(debut1, premiere.getDebut());
        assertEquals(debut2, premiere.getFin());
    }

    @Test
    @DisplayName("Deuxième embauche n'a pas de date de fin")
    void testDeuxiemeEmbauchePassDateFin() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        diplome.nouvelleEmbauche(club2, LocalDate.of(2024, 6, 1));
        
        List<Embauche> emplois = diplome.emplois();
        Embauche deuxieme = emplois.get(1);
        
        assertNull(deuxieme.getFin());
    }

    @Test
    @DisplayName("Changement d'employeur plusieurs fois")
    void testChangementMultipleEmployeur() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        assertEquals(club1, diplome.employeurActuel());
        
        diplome.nouvelleEmbauche(club2, LocalDate.of(2024, 6, 1));
        assertEquals(club2, diplome.employeurActuel());
        
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 12, 1));
        assertEquals(club1, diplome.employeurActuel());
    }

    @Test
    @DisplayName("Historique de 3 emplois est correct")
    void testHistoriqueDe3Emplois() {
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 1, 1));
        diplome.nouvelleEmbauche(club2, LocalDate.of(2024, 6, 1));
        diplome.nouvelleEmbauche(club1, LocalDate.of(2024, 12, 1));
        
        List<Embauche> emplois = diplome.emplois();
        assertEquals(3, emplois.size());
        
        // Vérifier les fins de chaque embauche
        assertEquals(LocalDate.of(2024, 6, 1), emplois.get(0).getFin());
        assertEquals(LocalDate.of(2024, 12, 1), emplois.get(1).getFin());
        assertNull(emplois.get(2).getFin());
    }

    @Test
    @DisplayName("Possesseur du diplôme est correct")
    void testPossesseurDiplome() {
        assertEquals(plongeur, diplome.getPossesseur());
    }

    @Test
    @DisplayName("Numéro de diplôme est sauvegardé")
    void testNumeroDiplome() {
        assertEquals(5001, diplome.getNumeroDiplome());
    }

    @Test
    @DisplayName("Lista des emplois est vide initialement")
    void testListeEmploisVideInitialement() {
        assertEquals(0, diplome.emplois().size());
    }
}
