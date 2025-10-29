package com.example.bms.model;


import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Movie extends BaseModel{

    private String name;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows;
}
