package com.editor.Entity;

import java.util.*;

public class Macro {
    private String nom;
    private List<Action> actions;

    public Macro(String nom) {
        this.nom = nom;
        this.actions = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void ajouterAction(Action a) {
        actions.add(a);
    }

    public void rejouer(Document doc) {
        for (Action a : actions) {
            a.executer(doc);
        }
    }

    public void vider() {
        actions.clear();
    }
}
