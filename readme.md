# Éditeur de Texte - Version 1

## Description
Un éditeur de texte contrôlé développé en Java avec JavaFX, permettant la manipulation de texte via des commandes explicites plutôt que par saisie directe.

## Fonctionnalités

### 🎯 Actions principales
- **Sélectionner** : Définir une zone de texte via positions début/fin
- **Insérer** : Ajouter du texte à une position spécifique
- **Supprimer** : Effacer une sélection de texte
- **Copier** : Copier la sélection dans le presse-papiers
- **Couper** : Copier et supprimer la sélection
- **Coller** : Insérer le contenu du presse-papiers à une position
- **Remplacer** : Remplacer la sélection par le contenu du presse-papiers

### 📁 Gestion des fichiers
- Nouveau document
- Ouvrir un fichier existant
- Sauvegarder le document
- Sauvegarder sous un nouveau nom

### ✨ Caractéristiques techniques
- Interface contrôlée (TextArea en lecture seule)
- Gestion des caractères spéciaux (retours à la ligne, tabulations)
- Position automatique après insertion/collage
- Affichage de la taille du document en temps réel
- Validation des positions et tailles

## Installation et Exécution

### Prérequis
- Java 17 ou supérieur
- JavaFX 17 ou supérieur

### Compilation et exécution
```bash
# Compilation
javac --module-path <chemin-vers-javafx> --add-modules javafx.controls,javafx.fxml -d out src/com/editor/*.java src/com/editor/Entity/*.java

# Exécution
java --module-path <chemin-vers-javafx> --add-modules javafx.controls,javafx.fxml -cp out com.editor.Main