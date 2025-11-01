package com.editor.Entity;

public class ActionSuppression extends Action {
    private int position;
    private String texteSupprime;

    public ActionSuppression(int position, String texteSupprime) {
        this.position = position;
        this.texteSupprime = texteSupprime;
    }

    @Override
    public void executer(Document document) {
        document.supprimerTexte(position, position + texteSupprime.length());
    }

    @Override
    public void annuler(Document document) {
        document.insererTexte(position, texteSupprime);
    }
}
