package com.editor.Entity;

import java.util.*;

public class EditeurTexte {
    private Document documentActif;
    private Historique historique;
    private PressePapier pressePapier;
    private Selection selection;
    private List<Macro> macros;
    private Macro macroEnCours;

    public EditeurTexte() {
        this.documentActif = new Document();
        this.historique = new Historique();
        this.pressePapier = new PressePapier();
        this.selection = new Selection();
        this.macros = new ArrayList<>();
        this.macroEnCours = null;
    }

    public Document getDocumentActif() {
        return documentActif;
    }

    public Historique getHistorique() {
        return historique;
    }

    public PressePapier getPressePapier() {
        return pressePapier;
    }

    public Selection getSelection() {
        return selection;
    }

    public List<Macro> getMacros() {
        return macros;
    }

    public void nouveauDocument() {
        documentActif = new Document();
    }

    public void ouvrir(String chemin) {
        documentActif.charger(chemin);
    }

    public void sauvegarder() {
        documentActif.sauvegarder(documentActif.getCheminFichier());
    }

    public void sauvegarderSous(String chemin) {
        documentActif.sauvegarder(chemin);
    }

    public void insererTexte(int pos, String texte) {
        ActionInsertion action = new ActionInsertion(pos, texte);
        action.executer(documentActif);
        historique.enregistrerAction(action);
        enregistrerDansMacro(action);
    }

    public void supprimerTexte(int debut, int fin) {
        String texteSupprime = documentActif.getContenu().substring(debut, fin);
        ActionSuppression action = new ActionSuppression(debut, texteSupprime);
        action.executer(documentActif);
        historique.enregistrerAction(action);
        enregistrerDansMacro(action);
    }

    public void afficher() {
        System.out.println(documentActif.getContenu());
    }

    public void annuler() {
        historique.annuler(documentActif);
    }

    public void retablir() {
        historique.retablir(documentActif);
    }

    public void copier() {
        if (!selection.estVide()) {
            String texte = selection.getTexte(documentActif);
            pressePapier.copier(texte);
        }
    }

    public void couper() {
        if (!selection.estVide()) {
            String texte = selection.getTexte(documentActif);
            pressePapier.copier(texte);
            supprimerTexte(selection.getDebut(), selection.getFin());
        }
    }

    public void coller(int pos) {
        String texte = pressePapier.coller();
        if (!selection.estVide()) {
            ActionRemplacement actionRemp = new ActionRemplacement(selection.getDebut(), selection.getFin(),
                    selection.getTexte(documentActif), texte);
            actionRemp.executer(documentActif);
            historique.enregistrerAction(actionRemp);
            enregistrerDansMacro(actionRemp);
        } else {
            ActionColler action = new ActionColler(pos, texte);
            action.executer(documentActif);
            historique.enregistrerAction(action);
            enregistrerDansMacro(action);
        }

    }

    public void setSelection(int debut, int fin) {
        selection.setSelection(debut, fin);
    }

    public void demarrerEnregistrementMacro(String nom) {
        macroEnCours = new Macro(nom);
    }

    public void arreterEnregistrementMacro() {
        if (macroEnCours != null) {
            macros.add(macroEnCours);
            macroEnCours = null;
        }
    }

    public void rejouerMacro(String nom) {
        for (Macro m : macros) {
            if (m.getNom().equals(nom)) {
                m.rejouer(documentActif);
                break;
            }
        }
    }

    private void enregistrerDansMacro(Action action) {
        if (macroEnCours != null) {
            macroEnCours.ajouterAction(action);
        }
    }
}
