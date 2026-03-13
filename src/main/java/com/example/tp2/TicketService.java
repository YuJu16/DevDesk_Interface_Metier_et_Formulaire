package com.example.tp2;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class TicketService {

    // ObservableList : notifie automatiquement la TableView lors d'ajouts/suppressions
    private final ObservableList<SupportTicket> tickets =
            FXCollections.observableArrayList();
    private long nextId = 1L; // compteur en mémoire ; remis à 1 à chaque démarrage

    // Expose la liste observable directement liée à la vue
    public ObservableList<SupportTicket> getTickets() {
        return tickets;
    }

    public SupportTicket addTicket(String title,
                                   String customerName,
                                   String priority,
                                   LocalDate createdAt,
                                   String description,
                                   boolean urgent,
                                   String status) {
        SupportTicket ticket = new SupportTicket(
                nextId++,           // affectation de l'id puis incrémentation
                title.trim(),       // suppression des espaces parasites
                customerName.trim(),
                priority,
                createdAt,
                description.trim(),
                urgent,
                status
        );
        tickets.add(ticket); // l'ajout déclenche la notification de la TableView
        return ticket;
    }

    public void deleteTicket(SupportTicket ticket) {
        if (ticket != null) {
            tickets.remove(ticket);
        }
    }

    public void preloadSamples() {
        if (!tickets.isEmpty()) { return; }

        addTicket(
                "Impossible de se connecter",
                "Société Alpha",
                "Haute",
                LocalDate.now(),
                "L'utilisateur indique un échec d'authentification sur le portail.",
                true,
                "Nouveau"
        );
        addTicket(
                "Export PDF incomplet",
                "Client Bêta",
                "Moyenne",
                LocalDate.now().minusDays(1),
                "Le rapport généré ne contient pas toutes les lignes attendues.",
                false,
                "En cours"
        );
    }
}
