package com.example.bms.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Ticket extends BaseModel{

    @ManyToOne
    private Show show;

    @ManyToOne
    private User user;

    @OneToMany
    List<ShowSeat> showSeatList;

    @Enumerated(EnumType.ORDINAL)
    private TicketStatus ticketStatus;

    private int amount;
}
