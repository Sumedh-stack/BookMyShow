package com.example.bms.model;

import jakarta.persistence.*;
import org.springframework.boot.context.event.SpringApplicationEvent;

import java.util.List;

@Entity
public class ShowSeat extends BaseModel{

   @ManyToOne
   private Show show;

   @ManyToOne
   private Seat seat;

  @Enumerated(EnumType.ORDINAL) // Searches on number are relative faster than strings
   private ShowSeatStatus showSeatStatus;

   @ManyToOne
   private Ticket ticket;

}
