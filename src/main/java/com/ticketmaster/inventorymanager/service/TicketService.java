package com.ticketmaster.inventorymanager.service;

import com.ticketmaster.inventorymanager.models.Ticket;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class TicketService {

    protected final List<Ticket> inventory = new CopyOnWriteArrayList<>();

    public void addTicket(final Ticket ticket) {
        inventory.add(ticket);
    }

    public Ticket findTicketById(final String ticketId) {
        return inventory.stream()
                .filter(t -> ticketId.equals(t.getTicketId()))
                .findFirst()
                .orElse(null);
    }

    public List<Ticket> getAvailableTickets() {
        return inventory.stream()
                .filter(t -> Boolean.TRUE.equals(t.getIsAvailable()))
                .collect(Collectors.toUnmodifiableList());
    }

    public boolean sellTicket(String ticketId) {
        Ticket ticket = findTicketById(ticketId);
        if(!Objects.isNull(ticket)){
            ticket.setTicketId(ticketId);
            return true;
        }
        return false;

    }
}
