package com.example.democss.model;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "showtime")
public class Showtime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate showdate;
    
    @DateTimeFormat(pattern = "HH:mm:ss")
    private LocalTime showtime;

    private Integer price;
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public Theater getTheater() { return theater; }
    public void setTheater(Theater theater) { this.theater = theater; }
    public LocalDate getShowdate() { return showdate; }
    public void setShowdate(LocalDate showdate) { this.showdate = showdate; }
    public LocalTime getShowtime() { return showtime; }
    public void setShowtime(LocalTime showtime) { this.showtime = showtime; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

}

