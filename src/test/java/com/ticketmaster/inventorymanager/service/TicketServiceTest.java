package com.ticketmaster.inventorymanager.service;

import com.ticketmaster.inventorymanager.models.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceTest {

    private TicketService ticketService;

    @BeforeEach
    void beforeEach() {
        ticketService = new TicketService();
    }

    @Test
    void testAddTicket() {
        Ticket ticket = new Ticket();
        ticket.setTicketId(UUID.randomUUID().toString());

        ticketService.addTicket(ticket);

        assertFalse(ticketService.inventory.isEmpty());
        assertEquals(1, ticketService.inventory.size());
        assertEquals(ticket, ticketService.inventory.get(0));
    }

    @Test
    void testFindTicketByIdFound() {
        Ticket ticket1 = new Ticket();
        ticket1.setTicketId("T1");
        Ticket ticket2 = new Ticket();
        ticket2.setTicketId("T2");

        ticketService.addTicket(ticket1);
        ticketService.addTicket(ticket2);

        Ticket found = ticketService.findTicketById("T2");

        assertNotNull(found);
        assertEquals("T2", found.getTicketId());
    }

    @Test
    void testFindTicketByIdNotFound() {
        Ticket ticket = new Ticket();
        ticket.setTicketId("T1");
        ticketService.addTicket(ticket);

        Ticket found = ticketService.findTicketById("NON_EXISTING_ID");

        assertNull(found);
    }

    @Test
    void testGetAvailableTickets() {
        Ticket availableTicket = new Ticket();
        availableTicket.setTicketId("T1");
        availableTicket.setIsAvailable(true);

        Ticket unavailableTicket = new Ticket();
        unavailableTicket.setTicketId("T2");
        unavailableTicket.setIsAvailable(false);

        Ticket nullAvailableTicket = new Ticket();
        nullAvailableTicket.setTicketId("T3");

        ticketService.addTicket(availableTicket);
        ticketService.addTicket(unavailableTicket);
        ticketService.addTicket(nullAvailableTicket);

        List<Ticket> availableTickets = ticketService.getAvailableTickets();

        assertEquals(1, availableTickets.size());
        assertEquals("T1", availableTickets.get(0).getTicketId());
    }

    @Test
    void testSellTicketTicketExists() {
        Ticket ticket = new Ticket();
        ticket.setTicketId("T1");
        ticketService.addTicket(ticket);

        boolean result = ticketService.sellTicket("T1");

        assertTrue(result);
        assertEquals("T1", ticketService.findTicketById("T1").getTicketId());
    }

    @Test
    void testSellTicketTicketDoesNotExist() {
        boolean result = ticketService.sellTicket("NON_EXISTING_ID");
        assertFalse(result);
    }
}