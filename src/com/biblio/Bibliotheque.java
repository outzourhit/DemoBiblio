package com.biblio;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
	private List<Livre> livres = new ArrayList<Livre>();
	
	public void ajouterLivre(Livre livre) {
		livres.add(livre);
	}

	public List<Livre> getLivres() {
		return livres;
	}
	public Livre rechercherParTitre(String titre) {
		for(Livre livre : livres) {
			if(livre.getTitre().equalsIgnoreCase(titre))
				return livre;
		}
		return null;
	}
}
