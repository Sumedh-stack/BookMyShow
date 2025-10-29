package com.example.bms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Theatre extends BaseModel{

    private String name;
    private String address;

    @OneToMany
    private List<Auditorium> auditoriumList;

    @ManyToOne
    private City city;
}
