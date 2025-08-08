package com.example.democss.Repository;

import com.example.democss.model.BookingSeat;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface BookingSeatRepository extends JpaRepository<BookingSeat, Integer> {
    @Query("SELECT bs FROM BookingSeat bs WHERE bs.showtime.id = :showtimeId")
    List<BookingSeat> findByShowtimeId(@Param("showtimeId") Integer showtimeId);
}
