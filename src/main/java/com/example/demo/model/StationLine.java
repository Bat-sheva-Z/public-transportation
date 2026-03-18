package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class StationLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Line line;

    @ManyToOne
    private Station station;

    private int stationOrder; // מספר התחנה במסלול (1, 2, 3...)

    public StationLine() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Line getLine() { return line; }
    public void setLine(Line line) { this.line = line; }
    public Station getStation() { return station; }
    public void setStation(Station station) { this.station = station; }
    public int getStationOrder() { return stationOrder; }
    public void setStationOrder(int stationOrder) { this.stationOrder = stationOrder; }
}