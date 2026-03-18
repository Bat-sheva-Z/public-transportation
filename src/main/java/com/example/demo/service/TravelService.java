package com.example.demo.service;

import com.example.demo.model.StationLine;
import com.example.demo.model.Travel;
import com.example.demo.repository.StationLineRepository;
import com.example.demo.repository.TravelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TravelService {

    @Autowired
    private TravelRepository travelRepository;

    // יצירת נסיעה חדשה (שיבוץ נהג, אוטובוס וקו לשעה מסוימת)
    public Travel createTravel(Travel travel) {
        if (travel == null) {
            throw new IllegalArgumentException("Travel object cannot be null");
        }
        return travelRepository.save(travel);
    }

    public List<Travel> getAllTravels() {
        return travelRepository.findAll();
    }

    /**
     * פונקציה לחישוב זמן הגעה משוער לתחנה.
     * ההנחה: זמן נסיעה בין כל תחנה לתחנה הוא דקה אחת.
     * הנוסחה: זמן יציאה + (מיקום התחנה במסלול * דקה)
     */
    public LocalTime calculateArrivalTime(LocalTime departureTime, int stationOrderInLine) {
        // stationOrderInLine - נניח שזו התחנה ה-5 במסלול, אז נוסיף 5 דקות
        return departureTime.plusMinutes(stationOrderInLine);
    }

    @Autowired
private StationLineRepository stationLineRepository;

// 1. חיפוש מתי קו מסוים מגיע לתחנה מסוימת
public List<LocalTime> getArrivalTimes(String lineNumber, Long stationId) {
    // מוצאים את המיקום של התחנה בתוך הקו המבוקש
    StationLine sl = stationLineRepository.findAll().stream()
        .filter(s -> s.getLine().getNumber().equals(lineNumber) && s.getStation().getId().equals(stationId))
        .findFirst()
        .orElse(null);

    if (sl == null) return List.of();

    int minutesToAdd = sl.getStationOrder(); // לפי האפיון: דקה לכל תחנה 

    // מוצאים את כל הנסיעות של הקו הזה ומחשבים זמן הגעה לתחנה
    return travelRepository.findAll().stream()
        .filter(t -> t.getLine().getNumber().equals(lineNumber))
        .map(t -> t.getDepartureTime().plusMinutes(minutesToAdd))
        .collect(Collectors.toList());
}

// 2. קבלת רשימת כל התחנות של קו מסוים (לפי סדר) [cite: 24]
public List<String> getLineStations(String lineNumber) {
    return stationLineRepository.findAll().stream()
        .filter(sl -> sl.getLine().getNumber().equals(lineNumber))
        .sorted((a, b) -> Integer.compare(a.getStationOrder(), b.getStationOrder()))
        .map(sl -> sl.getStation().getName())
        .collect(Collectors.toList());
}

// חיפוש נסיעות בשעה מסוימת
public List<Travel> getTravelsByTime(LocalTime time) {
    return travelRepository.findByDepartureTime(time);
}

// קבלת הנסיעה האחרונה ביום
public Travel getLastTravel() {
    List<Travel> travels = travelRepository.findAllOrderByDepartureTimeDesc();
    return travels.isEmpty() ? null : travels.get(0);
}
}