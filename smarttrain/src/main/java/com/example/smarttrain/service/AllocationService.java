package com.example.smarttrain.service;

import com.example.smarttrain.entity.Allocation;
import com.example.smarttrain.entity.Platform;
import com.example.smarttrain.entity.Train;
import com.example.smarttrain.repository.AllocationRepository;
import com.example.smarttrain.repository.PlatformRepository;
import com.example.smarttrain.repository.TrainRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AllocationService {

    private static final Logger logger = LoggerFactory.getLogger(AllocationService.class);
    private final TrainRepository trainRepository;
    private final PlatformRepository platformRepository;
    private final AllocationRepository allocationRepository;
    private final AllocationLogService logService;
    private final SimpMessagingTemplate messagingTemplate;

    public AllocationService(TrainRepository trainRepository, PlatformRepository platformRepository,
                             AllocationRepository allocationRepository, AllocationLogService logService,
                             SimpMessagingTemplate messagingTemplate) {
        this.trainRepository = trainRepository;
        this.platformRepository = platformRepository;
        this.allocationRepository = allocationRepository;
        this.logService = logService;
        this.messagingTemplate = messagingTemplate;
    }

    public void allocateAllTrains() {
        List<Train> trains = trainRepository.findAllSortedByPriorityAndArrival();
        for (Train train : trains) {
            allocateTrain(train);
        }
        broadcastUpdate();
    }

    public void allocateTrain(Train train) {
        List<Platform> candidates = findCompatiblePlatforms(train);
        if (candidates.isEmpty()) {
            logService.log("ALLOCATION_FAILURE", "No platform for train " + train.getId());
            return;
        }

        Platform bestPlatform = selectBestPlatform(candidates, train);
        createAllocation(train, bestPlatform);
        logService.log("ALLOCATION", "Train " + train.getId() + " to platform " + bestPlatform.getId());
    }

    private List<Platform> findCompatiblePlatforms(Train train) {
        return platformRepository.findAll().stream()
                .filter(p -> p.getLength() >= train.getLength())
                .filter(p -> p.getType().equals(train.getType()))
                .filter(p -> !hasOverlap(p, train.getArrivalTime(), train.getDepartureTime()))
                .collect(Collectors.toList());
    }

    private boolean hasOverlap(Platform platform, LocalDateTime start, LocalDateTime end) {
        return !allocationRepository.findOverlappingByPlatform(platform.getId(), start, end).isEmpty();
    }

    private Platform selectBestPlatform(List<Platform> candidates, Train train) {
        // Greedy: choose with minimum idle gap (simplified as least usage, count allocations)
        return candidates.stream()
                .min(Comparator.comparing(p -> allocationRepository.findByPlatformId(p.getId()).size()))
                .orElse(candidates.get(0));
    }

    private void createAllocation(Train train, Platform platform) {
        Allocation allocation = new Allocation();
        allocation.setTrainId(train.getId());
        allocation.setPlatformId(platform.getId());
        allocation.setAllocatedAt(LocalDateTime.now());
        allocation.setStatus("ALLOCATED");
        allocationRepository.save(allocation);
        platform.setStatus("OCCUPIED");
        platformRepository.save(platform);
    }

    public void reallocateOnDelay(Train delayedTrain) {
        // Find affected lower-priority trains
        List<Train> affected = trainRepository.findAllSortedByPriorityAndArrival().stream()
                .filter(t -> t.getPriority() < delayedTrain.getPriority())
                .filter(t -> t.getArrivalTime().isAfter(delayedTrain.getArrivalTime()))
                .collect(Collectors.toList());

        // Cancel their allocations
        for (Train t : affected) {
            Optional<Allocation> alloc = allocationRepository.findByTrainId(t.getId());
            alloc.ifPresent(a -> {
                a.setStatus("CANCELLED");
                allocationRepository.save(a);
                logService.log("CANCELLED", "Due to delay of " + delayedTrain.getId());
            });
        }

        // Reallocate delayed first, then affected
        allocateTrain(delayedTrain);
        for (Train t : affected) {
            allocateTrain(t);
        }
        broadcastUpdate();
    }

    private Optional<Allocation> findByTrainId(Long trainId) {
        return allocationRepository.findAll().stream().filter(a -> a.getTrainId().equals(trainId)).findFirst();
    }

    private void broadcastUpdate() {
        messagingTemplate.convertAndSend("/topic/allocations", "Allocations updated");
    }
}