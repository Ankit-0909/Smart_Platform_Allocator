package com.example.smarttrain.repository;

import com.example.smarttrain.entity.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    List<Allocation> findByPlatformId(Long platformId);
    // Ye 2 lines add kar de (bas !!
    Optional<Allocation> findByTrainId(Long trainId);
    List<Allocation> findAllByTrainId(Long trainId);

    @Query("SELECT a FROM Allocation a WHERE a.platformId = :platformId AND " +
            "((a.allocatedAt BETWEEN :start AND :end) OR " +
            "(a.allocatedAt + (SELECT t.departureTime - t.arrivalTime FROM Train t WHERE t.id = a.trainId) BETWEEN :start AND :end))")
    List<Allocation> findOverlappingByPlatform(Long platformId, LocalDateTime start, LocalDateTime end);
}