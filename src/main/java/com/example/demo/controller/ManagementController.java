package com.example.demo.controller;

import com.example.demo.model.Line;
import com.example.demo.model.StationLine;
import com.example.demo.model.Travel;
import com.example.demo.service.LineService;
import com.example.demo.service.TravelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/management")
public class ManagementController {

    @Autowired
    private LineService lineService;

    @Autowired
    private TravelService travelService;

    // יצירת קו חדש
    @PostMapping("/lines")
    public Line createLine(@RequestBody Line line) {
        return lineService.createLine(line);
    }
    
    // קבלת כל הקווים
    @GetMapping("/lines")
    public List<Line> getAllLines() {
        return lineService.getAllLines();
    }

    // הוספת תחנה לקו
    @PostMapping("/lines/{lineId}/stations/{stationId}")
    public StationLine addStationToLine(
            @PathVariable Long lineId,
            @PathVariable Long stationId,
            @RequestParam int order) {
        
        return lineService.addStationToLine(lineId, stationId, order);
    }

    // *** הוסף מכאן ***
    
    // יצירת נסיעה חדשה
    @PostMapping("/travels")
    public Travel createTravel(@RequestBody Travel travel) {
        return travelService.createTravel(travel);
    }

    // קבלת כל הנסיעות
    @GetMapping("/travels")
    public List<Travel> getAllTravels() {
        return travelService.getAllTravels();
    }

    // הסרת תחנה מקו
@DeleteMapping("/lines/{lineId}/stations/{stationId}")
public void removeStationFromLine(
        @PathVariable Long lineId,
        @PathVariable Long stationId) {
    lineService.removeStationFromLine(lineId, stationId);
}
}