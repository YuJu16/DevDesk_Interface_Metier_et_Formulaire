package com.example.tp2;

import java.time.LocalDate;

// Objet valeur immuable : tous les champs sont final, aucun setter
public class SupportTicket {

    private final long id;
    private final String title;
    private final String customerName;
    private final String priority;
    private final LocalDate createdAt; // stockée en mémoire comme type Java natif
    private final String description;
    private final boolean urgent;
    private final String status;

    // Constructeur complet : toutes les données sont injectées à la création
    public SupportTicket(long id,
                         String title,
                         String customerName,
                         String priority,
                         LocalDate createdAt,
                         String description,
                         boolean urgent,
                         String status) {
        this.id = id;
        this.title = title;
        this.customerName = customerName;
        this.priority = priority;
        this.createdAt = createdAt;
        this.description = description;
        this.urgent = urgent;
        this.status = status;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getCustomerName() { return customerName; }
    public String getPriority() { return priority; }
    public LocalDate getCreatedAt() { return createdAt; }
    public String getDescription() { return description; }
    public boolean isUrgent() { return urgent; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        // Représentation lisible pour les journaux et le débogage
        return "Ticket #" + id +
               " | " + title +
               " | " + customerName +
               " | " + priority +
               " | " + status +
               (urgent ? " | URGENT" : ""); // flag urgent affiché conditionnellement
    }
}
