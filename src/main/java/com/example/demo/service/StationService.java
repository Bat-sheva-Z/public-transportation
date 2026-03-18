package com.example.demo.service;

import com.example.demo.model.Station;
import com.example.demo.repository.StationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StationService {

    @Autowired
    private StationRepository stationRepository;

    public Station createStation(Station station) {
        if (station == null) {
            throw new IllegalArgumentException("Station object cannot be null");
        }
        return stationRepository.save(station);
    }

    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }
    
    // פונקציית עזר למציאת תחנה לפי מזהה (נצטרך אותה בהמשך)
    public Station getStationById(Long id) {
        return stationRepository.findById(id).orElse(null);
    }
}