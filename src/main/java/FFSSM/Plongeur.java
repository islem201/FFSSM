package FFSSM;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class Plongeur extends Personne {

	@Getter @Setter
	private GroupeSanguin groupe;
	
	private List<Licence> numLicences;

	public Plongeur(String nom) {
		super(nom);
		this.numLicences = new ArrayList<>();
	}

	public Plongeur(String nom, GroupeSanguin groupe) {
		super(nom);
		this.groupe = groupe;
		this.numLicences = new ArrayList<>();
	}

	public List<Licence> getLicences() {
		return numLicences;
	}

	public void addLicence(Licence licence) {
		this.numLicences.add(licence);
	}

}
