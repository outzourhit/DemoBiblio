package com.biblio;

public class Livre {
	private String titre;
	private String auteur;
	private boolean empreinte;
	
	public Livre(String titre, String auteur) {
		this.titre = titre;
		this.auteur = auteur;
		this.empreinte = false;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getAuteur() {
		return auteur;
	}

	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}

	public boolean isEmpreinte() {
		return empreinte;
	}

	public void setEmpreinte(boolean empreinte) {
		this.empreinte = empreinte;
	}

	@Override
	public String toString() {
		return "Livre [titre=" + titre + ", auteur=" + auteur + ", empreinte=" + (empreinte?"Oui":"Non") + "]";
	}
	
	
	
}
