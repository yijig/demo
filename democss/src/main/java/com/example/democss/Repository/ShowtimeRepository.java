package com.example.democss.Repository;


import com.example.democss.model.Showtime;
import com.example.democss.model.Theater;

import java.time.LocalDate;





import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ShowtimeRepository extends JpaRepository<Showtime, Integer> {
  @Query("SELECT DISTINCT s.theater FROM Showtime s WHERE s.movie.id = :movieId")
    List<Theater> findTheatersByMovie(@Param("movieId") Integer movieId);
  @Query("SELECT DISTINCT s FROM Showtime s WHERE s.movie.id = :movieId AND s.theater.id = :theaterId")
    List<Showtime> findDatesByMovieAndTheater(@Param("movieId") Integer movieId, @Param("theaterId") Integer theaterId);

    @Query("SELECT DISTINCT s FROM Showtime s WHERE s.movie.id = :movieId AND s.theater.id = :theaterId AND FUNCTION('DATE',s.showdate) = :date")
    List<Showtime> findTimes(@Param("movieId") Integer movieId, @Param("theaterId") Integer theaterId, @Param("date") LocalDate date);
}

  

