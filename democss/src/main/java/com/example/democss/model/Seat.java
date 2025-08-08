package com.example.democss.model;

import jakarta.persistence.*;

@Entity
@Table(name = "seat")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer colNumber;
    private Integer rowName;
    @ManyToOne
    @JoinColumn(name = "theater_id")
    private Theater theater;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getColNumber() { return colNumber; }
    public void setColNumber(Integer colNumber) { this.colNumber = colNumber; }
    public Integer getRowName() { return rowName; }
    public void setRowName(Integer rowName) { this.rowName = rowName; }
    public Theater getTheater() { return theater; }
    public void setTheater(Theater theater) { this.theater = theater; }
}
