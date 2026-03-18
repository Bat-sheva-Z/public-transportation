package com.example.demo.controller;

import com.example.demo.model.Travel;
import com.example.demo.service.TravelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/kalkav")
public class PassengerController {

    @Autowired
    private TravelService travelService;

    // 1. חיפוש לפי תחנה וקו: מתי הקו יגיע לתחנה? [cite: 18, 19, 20]
    @GetMapping("/arrival-times")
    public List<LocalTime> getArrivalTimes(
            @RequestParam String lineNumber,
            @RequestParam Long stationId) {
        return travelService.getArrivalTimes(lineNumber, stationId);
    }

    // 2. שמיעת (קבלת) כל תחנות הקו לפי סדר [cite: 21, 24]
    @GetMapping("/line-stations/{lineNumber}")
    public List<String> getLineStations(@PathVariable String lineNumber) {
        return travelService.getLineStations(lineNumber);
    }

    // חיפוש נסיעות בשעה מסוימת
    @GetMapping("/travels-by-time")
    public List<Travel> getTravelsByTime(@RequestParam String time) {
        LocalTime localTime = LocalTime.parse(time);
        return travelService.getTravelsByTime(localTime);
    }

    // קבלת הנסיעה האחרונה ביום
    @GetMapping("/last-travel")
    public Travel getLastTravel() {
        return travelService.getLastTravel();
    }
}