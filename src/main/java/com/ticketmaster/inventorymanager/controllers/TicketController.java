package com.ticketmaster.inventorymanager.controllers;

import com.ticketmaster.inventorymanager.models.Ticket;
import com.ticketmaster.inventorymanager.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<Void> addTicket(@RequestBody Ticket ticket) {
        ticketService.addTicket(ticket);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{ticketId}")
    public ResponseEntity<Ticket> findTicketById(@PathVariable String ticketId) {
        return ResponseEntity.ok(ticketService.findTicketById(ticketId));
    }

    @GetMapping("/available")
    public ResponseEntity<List<Ticket>> getAvailableTickets() {
        List<Ticket> availableTickets = ticketService.getAvailableTickets();
        return ResponseEntity.ok(availableTickets);
    }

    @PutMapping("/{ticketId}/sell")
    public ResponseEntity<String> sellTicket(@PathVariable String ticketId) {
        boolean success = ticketService.sellTicket(ticketId);
        if (success) {
            return ResponseEntity.ok("Ticket sold successfully.");
        } else {
            return ResponseEntity.badRequest().body("Ticket not found or already sold.");
        }
    }
}
