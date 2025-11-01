package com.editor.Entity;

public class ActionColler extends Action {
    private int position;
    private String texteColle;

    public ActionColler(int position, String texteColle) {
        this.position = position;
        this.texteColle = texteColle;
    }

    @Override
    public void executer(Document document) {
        document.insererTexte(position, texteColle);
    }

    @Override
    public void annuler(Document document) {
        document.supprimerTexte(position, position + texteColle.length());
    }
}
