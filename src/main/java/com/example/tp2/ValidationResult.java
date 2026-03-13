package com.example.tp2;

import java.util.Collections;
import java.util.List;

public class ValidationResult {

    private final boolean valid;
    private final List<String> errors;

    // Constructeur privé : utiliser les méthodes factory success() / failure()
    private ValidationResult(boolean valid, List<String> errors) {
        this.valid = valid;
        this.errors = errors;
    }

    // Factory : crée un résultat positif sans erreurs
    public static ValidationResult success() {
        return new ValidationResult(true, List.of());
    }

    // Factory : crée un résultat négatif avec la liste d'erreurs détectées
    public static ValidationResult failure(List<String> errors) {
        return new ValidationResult(false, List.copyOf(errors)); // défensive : copie immuable
    }

    public boolean isValid() { return valid; }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors); // prévient toute modification extérieure
    }
}
