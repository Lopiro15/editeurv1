package com.editor;

import com.editor.Entity.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class Main extends Application {
    private EditeurTexte editeur;
    private TextArea textArea;
    private Label statusLabel;
    private Label tailleLabel; // Nouveau label pour la taille du document

    // Champs de saisie pour les positions
    private TextField fieldDebut, fieldFin, fieldPosition;
    private TextArea fieldTexteSaisie;

    @Override
    public void start(Stage primaryStage) {
        editeur = new EditeurTexte();

        // Création de l'interface
        BorderPane root = new BorderPane();
        root.setTop(createMenuBar(primaryStage));
        root.setCenter(createMainArea());
        root.setBottom(createStatusBar());
        root.setRight(createControlPanel());

        Scene scene = new Scene(root, 1000, 700);

        primaryStage.setTitle("Éditeur de Texte - Version Contrôlée");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Mettre à jour l'affichage initial
        updateDisplay();
    }

    private MenuBar createMenuBar(Stage stage) {
        MenuBar menuBar = new MenuBar();

        // Menu Fichier
        Menu menuFichier = new Menu("Fichier");
        MenuItem nouveau = new MenuItem("Nouveau");
        MenuItem ouvrir = new MenuItem("Ouvrir");
        MenuItem sauvegarder = new MenuItem("Sauvegarder");
        MenuItem sauvegarderSous = new MenuItem("Sauvegarder sous...");

        menuFichier.getItems().addAll(nouveau, ouvrir, sauvegarder, sauvegarderSous);

        menuBar.getMenus().addAll(menuFichier);

        // Gestion des événements
        nouveau.setOnAction(e -> nouveauDocument());
        ouvrir.setOnAction(e -> ouvrirDocument(stage));
        sauvegarder.setOnAction(e -> sauvegarderDocument());
        sauvegarderSous.setOnAction(e -> sauvegarderDocumentSous(stage));

        return menuBar;
    }

    private VBox createMainArea() {
        VBox mainArea = new VBox(10);
        mainArea.setPadding(new Insets(10));

        // Zone d'affichage du document (READONLY)
        Label labelAffichage = new Label("Contenu du document (lecture seule):");
        textArea = new TextArea();
        textArea.setEditable(false); // READONLY comme demandé
        textArea.setWrapText(true);
        textArea.setPrefHeight(500);

        mainArea.getChildren().addAll(labelAffichage, textArea);
        return mainArea;
    }

    private VBox createControlPanel() {
        VBox controlPanel = new VBox(15);
        controlPanel.setPadding(new Insets(10));
        controlPanel.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #ddd; -fx-border-width: 0 0 0 1;");
        controlPanel.setPrefWidth(350);

        // Section Informations document
        Label labelInfoDoc = new Label("Informations document");
        labelInfoDoc.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Label pour afficher la taille du document
        tailleLabel = new Label("Taille: 0 caractères");
        tailleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2980b9;");

        // Section Saisie de texte
        Label labelSaisie = new Label("Saisie de texte");
        labelSaisie.setStyle("-fx-font-weight: bold;");

        fieldTexteSaisie = new TextArea();
        fieldTexteSaisie.setPromptText("Entrez votre texte ici...\nUtilisez Enter pour les retours à la ligne");
        fieldTexteSaisie.setPrefRowCount(4);
        fieldTexteSaisie.setWrapText(true);

        // Section Positions
        Label labelPositions = new Label("Positions");
        labelPositions.setStyle("-fx-font-weight: bold;");

        HBox posBox = new HBox(5);
        posBox.getChildren().addAll(new Label("Position:"), fieldPosition = new TextField());
        fieldPosition.setPromptText("0");
        fieldPosition.setPrefWidth(80);

        // Bouton pour mettre la position à la fin du document
        Button btnPositionFin = new Button("Fin");
        btnPositionFin.setOnAction(e -> mettrePositionFin());
        btnPositionFin.setStyle("-fx-font-size: 10px;");

        posBox.getChildren().add(btnPositionFin);

        HBox selectionBox = new HBox(5);
        selectionBox.getChildren().addAll(new Label("Début:"), fieldDebut = new TextField());
        fieldDebut.setPromptText("0");
        fieldDebut.setPrefWidth(70);
        selectionBox.getChildren().addAll(new Label("Fin:"), fieldFin = new TextField());
        fieldFin.setPromptText("0");
        fieldFin.setPrefWidth(70);

        // Informations sur les caractères spéciaux
        Label labelInfo = new Label(
                "Caractères spéciaux supportés:\n• Retour à la ligne (Enter)\n• Tabulation (Tab)\n• Retour chariot");
        labelInfo.setStyle("-fx-font-size: 10px; -fx-text-fill: #666;");
        labelInfo.setWrapText(true);

        // Boutons d'actions
        Label labelActions = new Label("Actions");
        labelActions.setStyle("-fx-font-weight: bold;");

        Button btnInserer = new Button("Insérer à position");
        btnInserer.setOnAction(e -> insererTexte());
        btnInserer.setMaxWidth(Double.MAX_VALUE);

        Button btnSelectionner = new Button("Sélectionner");
        btnSelectionner.setOnAction(e -> selectionner());
        btnSelectionner.setMaxWidth(Double.MAX_VALUE);

        Button btnSupprimer = new Button("Supprimer sélection");
        btnSupprimer.setOnAction(e -> supprimerSelection());
        btnSupprimer.setMaxWidth(Double.MAX_VALUE);

        Button btnCopier = new Button("Copier sélection");
        btnCopier.setOnAction(e -> copier());
        btnCopier.setMaxWidth(Double.MAX_VALUE);

        Button btnCouper = new Button("Couper sélection");
        btnCouper.setOnAction(e -> couper());
        btnCouper.setMaxWidth(Double.MAX_VALUE);

        Button btnColler = new Button("Coller à position");
        btnColler.setOnAction(e -> coller());
        btnColler.setMaxWidth(Double.MAX_VALUE);

        Button btnRemplacer = new Button("Remplacer sélection");
        btnRemplacer.setOnAction(e -> remplacerSelection());
        btnRemplacer.setMaxWidth(Double.MAX_VALUE);

        VBox actionsBox = new VBox(5);
        actionsBox.getChildren().addAll(
                btnInserer, btnSelectionner, btnSupprimer,
                btnCopier, btnCouper, btnColler, btnRemplacer);

        controlPanel.getChildren().addAll(
                labelInfoDoc, tailleLabel,
                new Separator(),
                labelSaisie, fieldTexteSaisie,
                labelPositions, posBox, selectionBox,
                labelInfo,
                new Separator(),
                labelActions, actionsBox);

        return controlPanel;
    }

    private HBox createStatusBar() {
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(5, 10, 5, 10));
        statusBar.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: #c0c0c0; -fx-border-width: 1 0 0 0;");

        statusLabel = new Label("Prêt - Utilisez les contrôles pour modifier le document");
        statusBar.getChildren().add(statusLabel);

        return statusBar;
    }

    private void nouveauDocument() {
        editeur.nouveauDocument();
        updateDisplay();
        updateStatus("Nouveau document créé");
    }

    private void ouvrirDocument(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Ouvrir un document");
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            editeur.ouvrir(file.getAbsolutePath());
            updateDisplay();
            updateStatus("Document chargé: " + file.getName());
        }
    }

    private void sauvegarderDocument() {
        if (editeur.getDocumentActif().getCheminFichier() != null) {
            editeur.sauvegarder();
            updateStatus("Document sauvegardé");
        } else {
            sauvegarderDocumentSous(null);
        }
    }

    private void sauvegarderDocumentSous(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder le document");
        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            editeur.sauvegarderSous(file.getAbsolutePath());
            updateStatus("Document sauvegardé sous: " + file.getName());
        }
    }

    private void insererTexte() {
        try {
            int position = Integer.parseInt(fieldPosition.getText());
            String texte = fieldTexteSaisie.getText();

            if (texte.isEmpty()) {
                updateStatus("Erreur: Aucun texte à insérer");
                return;
            }

            // Vérifier que la position est valide
            String contenu = editeur.getDocumentActif().getContenu();
            if (position < 0 || position > contenu.length()) {
                updateStatus("Erreur: Position hors limites (0-" + contenu.length() + ")");
                return;
            }

            editeur.insererTexte(position, texte);
            updateDisplay();

            // Calculer la nouvelle position (fin du texte inséré)
            int nouvellePosition = position + texte.length();
            fieldPosition.setText(String.valueOf(nouvellePosition));

            // Afficher un aperçu du texte inséré (avec échappement des caractères spéciaux)
            String apercu = texte.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
            if (apercu.length() > 50) {
                apercu = apercu.substring(0, 47) + "...";
            }
            updateStatus("Texte inséré à la position " + position +
                    " → Nouvelle position: " + nouvellePosition +
                    " - Texte: '" + apercu + "'");

            // Vider le champ de saisie
            fieldTexteSaisie.clear();

        } catch (NumberFormatException e) {
            updateStatus("Erreur: Position invalide");
        }
    }

    private void selectionner() {
        try {
            int debut = Integer.parseInt(fieldDebut.getText());
            int fin = Integer.parseInt(fieldFin.getText());
            String contenu = editeur.getDocumentActif().getContenu();

            if (debut < 0 || fin > contenu.length() || debut > fin) {
                updateStatus("Erreur: Positions de sélection invalides (0-" + contenu.length() + ")");
                return;
            }

            editeur.setSelection(debut, fin);
            String texteSelectionne = editeur.getSelection().getTexte(editeur.getDocumentActif());

            // Afficher un aperçu de la sélection (avec échappement des caractères spéciaux)
            String apercu = texteSelectionne.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
            if (apercu.length() > 30) {
                apercu = apercu.substring(0, 27) + "...";
            }

            updateStatus("Sélection définie de " + debut + " à " + fin +
                    " (" + (fin - debut) + " caractères): '" + apercu + "'");

        } catch (NumberFormatException e) {
            updateStatus("Erreur: Positions de sélection invalides");
        }
    }

    private void supprimerSelection() {
        try {
            int debut = Integer.parseInt(fieldDebut.getText());
            int fin = Integer.parseInt(fieldFin.getText());
            String contenu = editeur.getDocumentActif().getContenu();

            if (debut < 0 || fin > contenu.length() || debut > fin) {
                updateStatus("Erreur: Positions de suppression invalides (0-" + contenu.length() + ")");
                return;
            }

            if (!editeur.getSelection().estVide()) {
                String texteASupprimer = editeur.getSelection().getTexte(editeur.getDocumentActif());
                editeur.supprimerTexte(debut, fin);
                updateDisplay();

                // Afficher un aperçu du texte supprimé
                String apercu = texteASupprimer.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
                if (apercu.length() > 30) {
                    apercu = apercu.substring(0, 27) + "...";
                }
                updateStatus("Sélection supprimée: '" + apercu + "'");
            } else {
                updateStatus("Aucune sélection à supprimer");
            }

        } catch (NumberFormatException e) {
            updateStatus("Erreur: Positions de suppression invalides");
        }
    }

    private void copier() {
        if (!editeur.getSelection().estVide()) {
            editeur.copier();
            String texteCopie = editeur.getPressePapier().coller();

            // Afficher un aperçu du texte copié
            String apercu = texteCopie.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
            if (apercu.length() > 30) {
                apercu = apercu.substring(0, 27) + "...";
            }
            updateStatus("Texte copié: '" + apercu + "'");
        } else {
            updateStatus("Aucune sélection à copier");
        }
    }

    private void couper() {
        if (!editeur.getSelection().estVide()) {
            String texteACouper = editeur.getSelection().getTexte(editeur.getDocumentActif());
            editeur.couper();
            updateDisplay();

            // Afficher un aperçu du texte coupé
            String apercu = texteACouper.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
            if (apercu.length() > 30) {
                apercu = apercu.substring(0, 27) + "...";
            }
            updateStatus("Texte coupé: '" + apercu + "'");
        } else {
            updateStatus("Aucune sélection à couper");
        }
    }

    private void coller() {
        try {
            int position = Integer.parseInt(fieldPosition.getText());
            String contenu = editeur.getDocumentActif().getContenu();

            if (position < 0 || position > contenu.length()) {
                updateStatus("Erreur: Position de collage invalide (0-" + contenu.length() + ")");
                return;
            }

            String texteAColler = editeur.getPressePapier().coller();

            if (!texteAColler.isEmpty()) {
                editeur.coller(position);
                updateDisplay();

                // Calculer la nouvelle position (fin du texte collé)
                int nouvellePosition = position + texteAColler.length();
                fieldPosition.setText(String.valueOf(nouvellePosition));

                // Afficher un aperçu du texte collé
                String apercu = texteAColler.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
                if (apercu.length() > 30) {
                    apercu = apercu.substring(0, 27) + "...";
                }
                updateStatus("Texte collé à la position " + position +
                        " → Nouvelle position: " + nouvellePosition +
                        " - Texte: '" + apercu + "'");
            } else {
                updateStatus("Aucun texte dans le presse-papiers");
            }

        } catch (NumberFormatException e) {
            updateStatus("Erreur: Position de collage invalide");
        }
    }

    private void remplacerSelection() {
        if (!editeur.getSelection().estVide()) {
            String texteAColler = editeur.getPressePapier().coller();

            if (!texteAColler.isEmpty()) {
                int debut = editeur.getSelection().getDebut();
                int fin = editeur.getSelection().getFin();
                String ancienTexte = editeur.getSelection().getTexte(editeur.getDocumentActif());

                // Utiliser ActionRemplacement pour un remplacement propre
                ActionRemplacement action = new ActionRemplacement(debut, fin, ancienTexte, texteAColler);
                action.executer(editeur.getDocumentActif());
                editeur.getHistorique().enregistrerAction(action);

                updateDisplay();

                // Calculer la nouvelle position (fin du nouveau texte)
                int nouvellePosition = debut + texteAColler.length();
                fieldPosition.setText(String.valueOf(nouvellePosition));

                // Afficher des aperçus des textes
                String ancienApercu = ancienTexte.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");
                String nouveauApercu = texteAColler.replace("\n", "\\n").replace("\t", "\\t").replace("\r", "\\r");

                if (ancienApercu.length() > 20)
                    ancienApercu = ancienApercu.substring(0, 17) + "...";
                if (nouveauApercu.length() > 20)
                    nouveauApercu = nouveauApercu.substring(0, 17) + "...";

                updateStatus("Sélection remplacée → Nouvelle position: " + nouvellePosition +
                        " - '" + ancienApercu + "' -> '" + nouveauApercu + "'");
            } else {
                updateStatus("Aucun texte dans le presse-papiers pour le remplacement");
            }
        } else {
            updateStatus("Aucune sélection à remplacer");
        }
    }

    private void mettrePositionFin() {
        int taille = editeur.getDocumentActif().getContenu().length();
        fieldPosition.setText(String.valueOf(taille));
        updateStatus("Position définie à la fin du document: " + taille);
    }

    private void updateDisplay() {
        String contenu = editeur.getDocumentActif().getContenu();
        textArea.setText(contenu);

        // Mettre à jour la taille du document
        int taille = contenu.length();
        tailleLabel.setText("Taille: " + taille + " caractère" + (taille > 1 ? "s" : ""));
    }

    private void updateStatus(String message) {
        String status = message;
        if (editeur.getDocumentActif().estModifie()) {
            status += " • Modifié";
        }
        statusLabel.setText(status);
    }

    public static void main(String[] args) {
        launch(args);
    }
}