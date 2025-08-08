package com.example.democss.model;
import jakarta.persistence.*;


@Entity
@Table(name = "theater")
public class Theater {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String location;
    private Integer rows;
    private Integer cols;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getRows() { return rows; }
    public void setRows(Integer rows) { this.rows = rows; } 
    public Integer getCols() { return cols; }
    public void setCols(Integer cols) { this.cols = cols; }
}

