package com.editor.Entity;

public class ActionRemplacement extends Action {
    private int debut;
    private int fin;
    private String ancienTexte;
    private String nouveauTexte;

    public ActionRemplacement(int debut, int fin, String ancienTexte, String nouveauTexte) {
        this.debut = debut;
        this.fin = fin;
        this.ancienTexte = ancienTexte;
        this.nouveauTexte = nouveauTexte;
    }

    @Override
    public void executer(Document document) {
        // Supprimer l'ancien texte
        document.supprimerTexte(debut, fin);
        // Insérer le nouveau texte
        document.insererTexte(debut, nouveauTexte);
    }

    @Override
    public void annuler(Document document) {
        // Supprimer le texte inséré
        document.supprimerTexte(debut, debut + nouveauTexte.length());
        // Réinsérer le texte d'origine
        document.insererTexte(debut, ancienTexte);
    }

    @Override
    public String toString() {
        return "Remplacement [" + ancienTexte + " -> " + nouveauTexte + "]";
    }
}