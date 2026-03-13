package com.example.tp2;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class TicketTableApp extends Application {

    @Override
    public void start(Stage stage) {
        TicketService service = new TicketService();
        service.preloadSamples();

        TableView<SupportTicket> table = new TableView<>();

        // setCellValueFactory : définit comment extraire la valeur à afficher dans chaque cellule
        TableColumn<SupportTicket, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cell ->
                new ReadOnlyObjectWrapper<>(cell.getValue().getId()));

        TableColumn<SupportTicket, String> titleCol = new TableColumn<>("Titre");
        titleCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getTitle()));

        TableColumn<SupportTicket, String> customerCol = new TableColumn<>("Client");
        customerCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getCustomerName()));

        TableColumn<SupportTicket, String> priorityCol = new TableColumn<>("Priorité");
        priorityCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getPriority()));

        TableColumn<SupportTicket, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getCreatedAt().toString()));

        TableColumn<SupportTicket, String> statusCol = new TableColumn<>("Statut");
        statusCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().getStatus()));

        // Pour un booléen : conversion en texte lisible pour l'utilisateur
        TableColumn<SupportTicket, String> urgentCol = new TableColumn<>("Urgent");
        urgentCol.setCellValueFactory(cell ->
                new ReadOnlyStringWrapper(cell.getValue().isUrgent() ? "Oui" : "Non"));

        // Lie la liste observable : la table se rafraîchit automatiquement
        table.getColumns().addAll(idCol, titleCol, customerCol, priorityCol, dateCol, statusCol, urgentCol);
        table.setItems(service.getTickets());
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        BorderPane root = new BorderPane(table);
        Scene scene = new Scene(root, 980, 420);
        stage.setTitle("TP 02 - TableView JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
