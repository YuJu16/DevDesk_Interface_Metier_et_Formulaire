package com.example.tp2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TicketValidator {

    public ValidationResult validate(String title,
                                     String customerName,
                                     String priority,
                                     LocalDate createdAt,
                                     String description) {

        // Accumule les erreurs de validation (ne s'arrête pas au premier problème)
        List<String> errors = new ArrayList<>();

        // isBlank() = null ou chaîne vide / espaces uniquement (Java 11+)
        if (title == null || title.isBlank()) {
            errors.add("Le titre est obligatoire.");
        } else if (title.trim().length() < 5) {
            errors.add("Le titre doit contenir au moins 5 caractères.");
        }

        if (customerName == null || customerName.isBlank()) {
            errors.add("Le nom du client est obligatoire.");
        }

        if (priority == null || priority.isBlank()) {
            errors.add("La priorité doit être sélectionnée.");
        }

        if (createdAt == null) {
            errors.add("La date doit être renseignée.");
        }

        if (description == null || description.isBlank()) {
            errors.add("La description est obligatoire.");
        } else if (description.trim().length() < 10) {
            errors.add("La description doit contenir au moins 10 caractères.");
        }

        // Résultat unique : succès si aucune erreur, échec sinon
        return errors.isEmpty()
                ? ValidationResult.success()
                : ValidationResult.failure(errors);
    }
}
