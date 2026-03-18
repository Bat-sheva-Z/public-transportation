package com.example.demo.service;

import com.example.demo.model.Line;
import com.example.demo.model.Station;
import com.example.demo.model.StationLine;
import com.example.demo.repository.LineRepository;
import com.example.demo.repository.StationLineRepository;
import com.example.demo.repository.StationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LineService {

    @Autowired
    private LineRepository lineRepository;

    @Autowired
    private StationRepository stationRepository;

    @Autowired
    private StationLineRepository stationLineRepository;

    // יצירת קו חדש (למשל קו 402)
    public Line createLine(Line line) {
        if (line == null) {
            throw new IllegalArgumentException("Station object cannot be null");
        }
        return lineRepository.save(line);
    }

    public List<Line> getAllLines() {
        return lineRepository.findAll();
    }

    // הוספת תחנה לקו במיקום מסוים
    // אנחנו מקבלים את ה-ID של הקו, ה-ID של התחנה, והמספר הסידורי שלה במסלול
    public StationLine addStationToLine(Long lineId, Long stationId, int stationOrder) {
        Line line = lineRepository.findById(lineId).orElseThrow(() -> new RuntimeException("Line not found"));
        Station station = stationRepository.findById(stationId).orElseThrow(() -> new RuntimeException("Station not found"));

        StationLine stationLine = new StationLine();
        stationLine.setLine(line);      // קישור לקו
        stationLine.setStation(station); // קישור לתחנה
        stationLine.setStationOrder(stationOrder); // סדר התחנה (למשל: תחנה מספר 3 במסלול)

        return stationLineRepository.save(stationLine);
    }

    // הסרת תחנה מקו
public void removeStationFromLine(Long lineId, Long stationId) {
    // מצא את ה-StationLine המתאים
    StationLine stationLine = stationLineRepository.findAll().stream()
        .filter(sl -> sl.getLine().getId().equals(lineId) && 
                      sl.getStation().getId().equals(stationId))
        .findFirst()
        .orElseThrow(() -> new RuntimeException("StationLine not found"));
    
    int removedOrder = stationLine.getStationOrder();
    
    // מחק את ה-StationLine
    stationLineRepository.delete(stationLine);
    
    // עדכן את מספרי התחנות שאחריה (הקטן ב-1)
    List<StationLine> stationsToUpdate = stationLineRepository.findAll().stream()
        .filter(sl -> sl.getLine().getId().equals(lineId) && 
                      sl.getStationOrder() > removedOrder)
        .collect(Collectors.toList());
    
    for (StationLine sl : stationsToUpdate) {
        sl.setStationOrder(sl.getStationOrder() - 1);
        stationLineRepository.save(sl);
    }
}
}