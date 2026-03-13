package com.example.tp2;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class TicketManagerController {

    @FXML private TextField titleField;
    @FXML private TextField customerField;
    @FXML private ComboBox<String> priorityBox;
    @FXML private DatePicker datePicker;
    @FXML private TextArea descriptionArea;
    @FXML private CheckBox urgentCheck;
    @FXML private ComboBox<String> statusBox;
    @FXML private TableView<SupportTicket> ticketTable;
    @FXML private Label feedbackLabel;

    private final TicketService service   = new TicketService();
    private final TicketValidator validator = new TicketValidator();

    @FXML
    public void initialize() {
        priorityBox.getItems().addAll("Faible", "Moyenne", "Haute", "Critique");
        statusBox.getItems().addAll("Nouveau", "En cours", "Résolu");
        statusBox.setValue("Nouveau");
        datePicker.setValue(LocalDate.now());

        TableColumn<SupportTicket, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));

        TableColumn<SupportTicket, String> titleCol = new TableColumn<>("Titre");
        titleCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));

        TableColumn<SupportTicket, String> customerCol = new TableColumn<>("Client");
        customerCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getCustomerName()));

        TableColumn<SupportTicket, String> statusCol = new TableColumn<>("Statut");
        statusCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getStatus()));

        ticketTable.getColumns().addAll(idCol, titleCol, customerCol, statusCol);
        ticketTable.setItems(service.getTickets());
        ticketTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
    }

    @FXML
    private void handleSave() {
        ValidationResult result = validator.validate(
                titleField.getText(), customerField.getText(),
                priorityBox.getValue(), datePicker.getValue(),
                descriptionArea.getText());

        if (!result.isValid()) {
            feedbackLabel.setText(result.getErrors().stream().collect(Collectors.joining(" ")));
            return;
        }

        service.addTicket(
                titleField.getText(), customerField.getText(),
                priorityBox.getValue(), datePicker.getValue(),
                descriptionArea.getText(), urgentCheck.isSelected(),
                statusBox.getValue());

        handleReset();
        feedbackLabel.setText("Ticket créé avec succès.");
    }

    @FXML
    private void handleReset() {
        titleField.clear();
        customerField.clear();
        priorityBox.setValue(null);
        datePicker.setValue(LocalDate.now());
        descriptionArea.clear();
        urgentCheck.setSelected(false);
        statusBox.setValue("Nouveau");
    }

    @FXML
    private void handleDelete() {
        SupportTicket selected = ticketTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            service.deleteTicket(selected);
            feedbackLabel.setText("Ticket supprimé.");
        }
    }

    @FXML
    private void handlePreload() {
        service.preloadSamples();
        feedbackLabel.setText("Exemples chargés.");
    }
}
