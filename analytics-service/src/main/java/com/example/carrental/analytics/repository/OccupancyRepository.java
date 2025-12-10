package com.example.carrental.analytics.repository;

import com.example.carrental.analytics.model.OccupancyRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OccupancyRepository extends JpaRepository<OccupancyRecord, Long> {
}
