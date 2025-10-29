package com.example.bms.repository;

import com.example.bms.model.ShowSeat;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {

 //   @Query("Select for update")
  //  @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<ShowSeat> findAllByShowId(long showId);
}
