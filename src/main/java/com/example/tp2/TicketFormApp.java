package com.example.tp2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TicketFormApp extends Application {

    @Override
    public void start(Stage stage) {
        Label titleLabel = new Label("Création d'un ticket support");
        titleLabel.getStyleClass().add("page-title");

        TextField titleField = new TextField();
        titleField.setPromptText("Ex. Erreur d'authentification");

        TextField customerField = new TextField();
        customerField.setPromptText("Ex. Entreprise Durand");

        ComboBox<String> priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll("Faible", "Moyenne", "Haute", "Critique");
        priorityBox.setPromptText("Choisir une priorité");

        DatePicker datePicker = new DatePicker();

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Décrivez précisément le problème rencontré...");
        descriptionArea.setPrefRowCount(5);
        descriptionArea.setWrapText(true);

        CheckBox urgentCheck = new CheckBox("Ticket urgent");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Nouveau", "En cours", "Résolu");
        statusBox.setValue("Nouveau");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(12);
        formGrid.setPadding(new Insets(10));

        formGrid.add(new Label("Titre :"),       0, 0); formGrid.add(titleField,       1, 0);
        formGrid.add(new Label("Client :"),      0, 1); formGrid.add(customerField,    1, 1);
        formGrid.add(new Label("Priorité :"),    0, 2); formGrid.add(priorityBox,      1, 2);
        formGrid.add(new Label("Date :"),        0, 3); formGrid.add(datePicker,       1, 3);
        formGrid.add(new Label("Description :"), 0, 4); formGrid.add(descriptionArea,  1, 4);
        formGrid.add(new Label("Statut :"),      0, 5); formGrid.add(statusBox,        1, 5);
        formGrid.add(new Label("Options :"),     0, 6); formGrid.add(urgentCheck,      1, 6);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(120);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(col1, col2);

        Button saveButton  = new Button("Enregistrer");
        Button resetButton = new Button("Réinitialiser");
        HBox actionsBox = new HBox(10, saveButton, resetButton);

        Label statusLabel = new Label("Aucune action effectuée.");
        statusLabel.getStyleClass().add("status-label");

        VBox root = new VBox(16, titleLabel, formGrid, actionsBox, statusLabel);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 760, 520);
        stage.setTitle("TP 02 - Formulaire JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
