package com.editor.Entity;

public class PressePapier {
    private String contenu;

    public void copier(String texte) {
        this.contenu = texte;
    }

    public String coller() {
        return contenu != null ? contenu : "";
    }

    public void vider() {
        this.contenu = "";
    }
}
