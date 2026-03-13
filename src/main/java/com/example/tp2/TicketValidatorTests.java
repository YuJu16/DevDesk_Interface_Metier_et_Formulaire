package com.example.tp2;

import java.time.LocalDate;

public class TicketValidatorTests {

    public static void main(String[] args) {
        TicketValidator validator = new TicketValidator();

        ValidationResult ok = validator.validate(
                "Erreur de paiement", "Client Delta", "Critique",
                LocalDate.now(), "Le paiement par carte échoue systématiquement.");
        assert ok.isValid();

        ValidationResult missingTitle = validator.validate(
                "", "Client Delta", "Critique",
                LocalDate.now(), "Le paiement par carte échoue systématiquement.");
        assert !missingTitle.isValid();

        ValidationResult missingPriority = validator.validate(
                "Erreur de paiement", "Client Delta", null,
                LocalDate.now(), "Le paiement par carte échoue systématiquement.");
        assert !missingPriority.isValid();

        ValidationResult shortDescription = validator.validate(
                "Erreur de paiement", "Client Delta", "Critique",
                LocalDate.now(), "Trop court");
        assert !shortDescription.isValid();

        System.out.println("Tous les tests TicketValidator passent.");
    }
}
