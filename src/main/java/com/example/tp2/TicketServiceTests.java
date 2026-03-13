package com.example.tp2;

import java.time.LocalDate;

public class TicketServiceTests {

    public static void main(String[] args) {
        TicketService service = new TicketService();

        assert service.getTickets().isEmpty();

        SupportTicket ticket = service.addTicket(
                "Bug export CSV", "Client Omega", "Moyenne",
                LocalDate.now(),
                "L'export CSV retourne un fichier vide malgré la présence de données.",
                false, "Nouveau");

        assert service.getTickets().size() == 1;
        assert ticket.getId() == 1L;

        service.deleteTicket(ticket);
        assert service.getTickets().isEmpty();

        System.out.println("Tous les tests TicketService passent.");
    }
}
