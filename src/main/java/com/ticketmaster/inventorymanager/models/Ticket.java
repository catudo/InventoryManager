package com.ticketmaster.inventorymanager.models;

import lombok.Data;

@Data
public class Ticket {
    private String  ticketId;
    private String  eventName;
    private Double  price;
    private Boolean isAvailable;
}
