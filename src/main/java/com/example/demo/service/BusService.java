package com.example.demo.service;

import com.example.demo.model.Bus;
import com.example.demo.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    // יצירת אוטובוס חדש
    public Bus createBus(Bus bus) {
        if (bus == null) {
            throw new IllegalArgumentException("Bus object cannot be null");
        }
        return busRepository.save(bus);
    }

    // קבלת כל האוטובוסים
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }
}