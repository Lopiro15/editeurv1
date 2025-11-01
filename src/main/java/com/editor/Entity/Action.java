package com.editor.Entity;

public abstract class Action {
    public abstract void executer(Document document);

    public abstract void annuler(Document document);
}
