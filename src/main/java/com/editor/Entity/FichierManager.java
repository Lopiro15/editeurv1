package com.editor.Entity;

import java.io.IOException;
import java.nio.file.*;

public class FichierManager {
    public static String lireFichier(String chemin) throws IOException {
        return Files.readString(Path.of(chemin));
    }

    public static void ecrireFichier(String chemin, String contenu) throws IOException {
        Files.writeString(Path.of(chemin), contenu);
    }

    public static boolean existe(String chemin) {
        return Files.exists(Path.of(chemin));
    }
}
