package com.example.demo.repository;

import com.example.demo.model.StationLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StationLineRepository extends JpaRepository<StationLine, Long> {
}