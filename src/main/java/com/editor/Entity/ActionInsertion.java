package com.editor.Entity;

public class ActionInsertion extends Action {
    private int position;
    private String texte;

    public ActionInsertion(int position, String texte) {
        this.position = position;
        this.texte = texte;
    }

    @Override
    public void executer(Document document) {
        document.insererTexte(position, texte);
    }

    @Override
    public void annuler(Document document) {
        document.supprimerTexte(position, position + texte.length());
    }
}
