package com.editor.Entity;

public class Selection {
    private int debut;
    private int fin;

    public Selection() {
        this.debut = 0;
        this.fin = 0;
    }

    public void setSelection(int debut, int fin) {
        this.debut = debut;
        this.fin = fin;
    }

    public int getDebut() {
        return debut;
    }

    public int getFin() {
        return fin;
    }

    public String getTexte(Document doc) {
        if (estVide())
            return "";
        return doc.getContenu().substring(debut, fin);
    }

    public void effacerSelection(Document doc) {
        if (!estVide())
            doc.supprimerTexte(debut, fin);
    }

    public boolean estVide() {
        return debut == fin;
    }
}
