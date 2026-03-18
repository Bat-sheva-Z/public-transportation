package com.example.demo.controller;

import com.example.demo.model.Bus;
import com.example.demo.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses") // כתובת הבסיס לכל הפעולות בקובץ הזה
public class BusController {

    @Autowired
    private BusService busService;

    // יצירת אוטובוס חדש (POST)
    @PostMapping
    public Bus createBus(@RequestBody Bus bus) {
        return busService.createBus(bus);
    }

    // קבלת כל האוטובוסים (GET)
    @GetMapping
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }
}
