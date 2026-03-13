package com.example.tp2;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class TicketManagerApp extends Application {

    @Override
    public void start(Stage stage) {
        TicketService service   = new TicketService();
        TicketValidator validator = new TicketValidator();

        Label titleLabel = new Label("Gestionnaire de tickets support");
        titleLabel.getStyleClass().add("page-title");

        TextField titleField    = new TextField();
        titleField.setPromptText("Titre du ticket");
        TextField customerField = new TextField();
        customerField.setPromptText("Nom du client");

        ComboBox<String> priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll("Faible", "Moyenne", "Haute", "Critique");
        priorityBox.setPromptText("Priorité");

        DatePicker datePicker = new DatePicker(LocalDate.now());

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Décrire le problème...");
        descriptionArea.setWrapText(true);
        descriptionArea.setPrefRowCount(4);

        CheckBox urgentCheck = new CheckBox("Urgent");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Nouveau", "En cours", "Résolu");
        statusBox.setValue("Nouveau");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(12);
        formGrid.add(new Label("Titre :"),       0, 0); formGrid.add(titleField,       1, 0);
        formGrid.add(new Label("Client :"),      0, 1); formGrid.add(customerField,    1, 1);
        formGrid.add(new Label("Priorité :"),    0, 2); formGrid.add(priorityBox,      1, 2);
        formGrid.add(new Label("Date :"),        0, 3); formGrid.add(datePicker,       1, 3);
        formGrid.add(new Label("Description :"), 0, 4); formGrid.add(descriptionArea,  1, 4);
        formGrid.add(new Label("Statut :"),      0, 5); formGrid.add(statusBox,        1, 5);
        formGrid.add(new Label("Options :"),     0, 6); formGrid.add(urgentCheck,      1, 6);

        ColumnConstraints c1 = new ColumnConstraints(); c1.setPrefWidth(110);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(c1, c2);

        // --- Table ---
        TableView<SupportTicket> table = new TableView<>();

        TableColumn<SupportTicket, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));

        TableColumn<SupportTicket, String> titleCol = new TableColumn<>("Titre");
        titleCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));

        TableColumn<SupportTicket, String> customerCol = new TableColumn<>("Client");
        customerCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCustomerName()));

        TableColumn<SupportTicket, String> priorityCol = new TableColumn<>("Priorité");
        priorityCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getPriority()));

        TableColumn<SupportTicket, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCreatedAt().toString()));

        TableColumn<SupportTicket, String> statusCol = new TableColumn<>("Statut");
        statusCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getStatus()));

        TableColumn<SupportTicket, String> urgentCol = new TableColumn<>("Urgent");
        urgentCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().isUrgent() ? "Oui" : "Non"));

        table.getColumns().addAll(idCol, titleCol, customerCol, priorityCol, dateCol, statusCol, urgentCol);
        table.setItems(service.getTickets());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        // --- Boutons & feedback ---
        Button saveButton    = new Button("Enregistrer");
        Button resetButton   = new Button("Réinitialiser");
        Button deleteButton  = new Button("Supprimer la sélection");
        Button preloadButton = new Button("Charger des exemples");

        Label feedbackLabel = new Label("Prêt.");
        feedbackLabel.getStyleClass().add("status-label");

        Runnable resetForm = () -> {
            titleField.clear();
            customerField.clear();
            priorityBox.setValue(null);
            datePicker.setValue(LocalDate.now());
            descriptionArea.clear();
            urgentCheck.setSelected(false);
            statusBox.setValue("Nouveau");
        };

        saveButton.setOnAction(event -> {
            ValidationResult result = validator.validate(
                    titleField.getText(), customerField.getText(),
                    priorityBox.getValue(), datePicker.getValue(),
                    descriptionArea.getText());

            if (!result.isValid()) {
                String message = result.getErrors().stream().collect(Collectors.joining(" "));
                feedbackLabel.setText("Erreurs : " + message);
                feedbackLabel.getStyleClass().remove("success-label");
                feedbackLabel.getStyleClass().add("error-label");
                return;
            }

            SupportTicket created = service.addTicket(
                    titleField.getText(), customerField.getText(),
                    priorityBox.getValue(), datePicker.getValue(),
                    descriptionArea.getText(), urgentCheck.isSelected(),
                    statusBox.getValue());

            feedbackLabel.setText("Ticket créé avec succès : #" + created.getId());
            feedbackLabel.getStyleClass().remove("error-label");
            if (!feedbackLabel.getStyleClass().contains("success-label")) {
                feedbackLabel.getStyleClass().add("success-label");
            }
            resetForm.run();
        });

        resetButton.setOnAction(event -> {
            resetForm.run();
            feedbackLabel.setText("Formulaire réinitialisé.");
            feedbackLabel.getStyleClass().remove("error-label");
        });

        deleteButton.setOnAction(event -> {
            SupportTicket selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                feedbackLabel.setText("Veuillez sélectionner un ticket à supprimer.");
                feedbackLabel.getStyleClass().remove("success-label");
                if (!feedbackLabel.getStyleClass().contains("error-label")) {
                    feedbackLabel.getStyleClass().add("error-label");
                }
                return;
            }
            service.deleteTicket(selected);
            feedbackLabel.setText("Ticket supprimé : #" + selected.getId());
            feedbackLabel.getStyleClass().remove("error-label");
            if (!feedbackLabel.getStyleClass().contains("success-label")) {
                feedbackLabel.getStyleClass().add("success-label");
            }
        });

        preloadButton.setOnAction(event -> {
            service.preloadSamples();
            feedbackLabel.setText("Jeu de données de démonstration chargé.");
            feedbackLabel.getStyleClass().remove("error-label");
            if (!feedbackLabel.getStyleClass().contains("success-label")) {
                feedbackLabel.getStyleClass().add("success-label");
            }
        });

        // --- Mise en page ---
        HBox buttonBar = new HBox(10, saveButton, resetButton, deleteButton, preloadButton);
        VBox formBox   = new VBox(14, titleLabel, formGrid, buttonBar);
        formBox.setPadding(new Insets(20));
        formBox.getStyleClass().add("form-panel");

        VBox centerBox = new VBox(12, new Label("Tickets enregistrés"), table);
        centerBox.setPadding(new Insets(20));
        VBox.setVgrow(table, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setLeft(formBox);
        root.setCenter(centerBox);
        root.setBottom(feedbackLabel);
        BorderPane.setMargin(feedbackLabel, new Insets(10, 20, 20, 20));

        Scene scene = new Scene(root, 1250, 650);
        String css = getClass().getResource("/com/example/tp2/ticket-manager.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setTitle("TP 02 - Gestionnaire de tickets JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
