package com.example.bms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "shows")
public class Show extends BaseModel{

    @OneToMany(mappedBy = "show")
    private List<ShowSeat> showSeatList;

    @OneToMany
    private List<Ticket> tickets;

    @ManyToOne
    private Movie movie;

    private Date startTime;

    private Date endTime;

    @ManyToOne
    private Auditorium auditorium;


}
