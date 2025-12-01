/**
 * @(#) Plongee.java
 */
package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Plongee {

	public Site lieu;

	public DiplomeDeMoniteur chefDePalanquee;

	public LocalDate date;

	public int profondeur;

	public int duree;
	
	private List<Licence> participants;

	public Plongee(Site lieu, DiplomeDeMoniteur chefDePalanquee, LocalDate date, int profondeur, int duree) {
		this.lieu = lieu;
		this.chefDePalanquee = chefDePalanquee;
		this.date = date;
		this.profondeur = profondeur;
		this.duree = duree;
		this.participants = new ArrayList<>();
	}

	public void ajouteParticipant(Licence participant) {
		if (participant != null) {
			this.participants.add(participant);
		}
	}

	/**
	 * Détermine si la plongée est conforme. 
	 * Une plongée est conforme si tous les plongeurs de la palanquée ont une
	 * licence valide à la date de la plongée
	 * @return vrai si la plongée est conforme
	 */
	public boolean estConforme() {
		if (participants.isEmpty()) {
			return true;
		}
		for (Licence licence : participants) {
			if (!licence.estValide(date)) {
				return false;
			}
		}
		return true;
	}
	
	public List<Licence> getParticipants() {
		return participants;
	}

}
