package com.example.demo.repository;

import com.example.demo.model.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
@Repository
public interface TravelRepository extends JpaRepository<Travel, Long> {


  List<Travel> findByDepartureTime(LocalTime time);


  @Query("SELECT t FROM Travel t ORDER BY t.departureTime DESC")
List<Travel> findAllOrderByDepartureTimeDesc();
}