package com.example.bms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Auditorium extends BaseModel{

    private String name;

    private long capacity;

//    @OneToMany
//    private List<Show> showsList;

    @ManyToOne
    private Theatre theatre;

    @OneToMany(mappedBy = "auditorium")
    List<Seat> seats;

}
