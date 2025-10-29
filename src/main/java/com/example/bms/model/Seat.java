package com.example.bms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Entity
@Getter
@Setter
public class Seat extends BaseModel{

    private int seatNumber;
    private int rowVal;
    private int colVal;

    @Enumerated(EnumType.ORDINAL)
    private SeatType seatType;

    @ManyToOne
    private Auditorium auditorium;

//    @OneToMany
//    private List<ShowSeat> showSeatList;
}


// 1 seat -> 1 aud

//  1 aud -> multiple seats