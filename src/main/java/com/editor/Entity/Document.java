package com.editor.Entity;

import java.io.IOException;
import java.nio.file.*;

public class Document {
    private String contenu;
    private String cheminFichier;
    private boolean modifie;

    public Document() {
        this.contenu = "";
        this.cheminFichier = null;
        this.modifie = false;
    }

    public String getContenu() {
        return contenu;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setContenu(String texte) {
        this.contenu = texte;
        this.modifie = true;
    }

    public void insererTexte(int pos, String texte) {
        contenu = contenu.substring(0, pos) + texte + contenu.substring(pos);
        modifie = true;
    }

    public void supprimerTexte(int debut, int fin) {
        contenu = contenu.substring(0, debut) + contenu.substring(fin);
        modifie = true;
    }

    public boolean estModifie() {
        return modifie;
    }

    public void sauvegarder(String chemin) {
        try {
            Files.writeString(Path.of(chemin), contenu);
            this.cheminFichier = chemin;
            modifie = false;
        } catch (IOException e) {
            System.err.println("Erreur de sauvegarde : " + e.getMessage());
        }
    }

    public void charger(String chemin) {
        try {
            this.contenu = Files.readString(Path.of(chemin));
            this.cheminFichier = chemin;
            modifie = false;
        } catch (IOException e) {
            System.err.println("Erreur de chargement : " + e.getMessage());
        }
    }
}
