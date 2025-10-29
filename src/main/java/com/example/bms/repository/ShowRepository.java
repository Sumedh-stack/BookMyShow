package com.example.bms.repository;

import com.example.bms.model.Movie;
import com.example.bms.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Movie,Long> {

    Optional<Show> findById(long id);
}
