package com.example.democss.Repository;

import com.example.democss.model.Seat;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SeatRepository extends JpaRepository<Seat, Integer> {
    List<Seat> findByTheaterId(Integer theaterId);



  

    @Query("SELECT s FROM Seat s WHERE s.theater.id = :theaterId AND s.rowName = :row AND s.colNumber = :col")
Optional<Seat> findSeatByTheaterIdAndRowAndCol(@Param("theaterId") Integer theaterId,
                                               @Param("row") Integer row,
                                               @Param("col") Integer col);
}
