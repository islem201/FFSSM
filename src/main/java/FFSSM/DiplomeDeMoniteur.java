/**
 * @(#) Moniteur.java
 */
package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class DiplomeDeMoniteur {

    private final int numeroDiplome;
    @Getter
    private final Plongeur possesseur;
    
    private List<Embauche> emplois;

    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.numeroDiplome = numeroDiplome;
        this.possesseur = possesseur;
        this.emplois = new ArrayList<>();
    }

    /**
     * Si ce moniteur n'a pas d'embauche, ou si sa dernière embauche est terminée,
     * ce moniteur n'a pas d'employeur.
     * @return l'employeur actuel de ce moniteur ou null s'il n'en a pas
     */
    public Club employeurActuel() {
        if (emplois.isEmpty()) {
            return null;
        }
        
        // Récupérer la dernière embauche
        Embauche derniere = emplois.get(emplois.size() - 1);
        
        // Si la dernière embauche est terminée (fin != null), pas d'employeur actuel
        if (derniere.getFin() != null) {
            return null;
        }
        
        return derniere.getEmployeur();
    }
    
    /**
     * Enregistrer une nouvelle embauche pour cet employeur
     * @param employeur le club employeur
     * @param debutNouvelle la date de début de l'embauche
     */
    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {
        // Créer une nouvelle embauche
        Embauche embauche = new Embauche(debutNouvelle, this, employeur);
        
        // Si il y a une embauche précédente en cours, la terminer
        if (!emplois.isEmpty()) {
            Embauche derniere = emplois.get(emplois.size() - 1);
            if (derniere.getFin() == null) {
                derniere.setFin(debutNouvelle);
            }
        }
        
        emplois.add(embauche);
    }

    public List<Embauche> emplois() {
        return new ArrayList<>(emplois);
    }
    
    public int getNumeroDiplome() {
        return numeroDiplome;
    }

}
