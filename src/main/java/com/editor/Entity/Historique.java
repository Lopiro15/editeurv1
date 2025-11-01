package com.editor.Entity;

import java.util.Stack;

public class Historique {
    private Stack<Action> pileAnnuler = new Stack<>();
    private Stack<Action> pileRetablir = new Stack<>();

    public void enregistrerAction(Action action) {
        pileAnnuler.push(action);
        pileRetablir.clear();
    }

    public void annuler(Document doc) {
        if (!pileAnnuler.isEmpty()) {
            Action a = pileAnnuler.pop();
            a.annuler(doc);
            pileRetablir.push(a);
        }
    }

    public void retablir(Document doc) {
        if (!pileRetablir.isEmpty()) {
            Action a = pileRetablir.pop();
            a.executer(doc);
            pileAnnuler.push(a);
        }
    }

    public void vider() {
        pileAnnuler.clear();
        pileRetablir.clear();
    }
}
