package com.example.smarttrain.service;

import com.example.smarttrain.entity.DelayInfo;
import com.example.smarttrain.entity.Train;
import com.example.smarttrain.repository.DelayInfoRepository;
import com.example.smarttrain.repository.TrainRepository;
import org.springframework.stereotype.Service;

@Service
public class DelayService {

    private final DelayInfoRepository repository;
    private final TrainRepository trainRepository;
    private final AllocationService allocationService;

    public DelayService(DelayInfoRepository repository, TrainRepository trainRepository, AllocationService allocationService) {
        this.repository = repository;
        this.trainRepository = trainRepository;
        this.allocationService = allocationService;
    }

    public void updateDelay(DelayInfo delayInfo) {
        Train train = trainRepository.findById(delayInfo.getTrainId()).orElseThrow();
        train.setArrivalTime(delayInfo.getNewArrival());
        train.setDepartureTime(delayInfo.getNewDeparture());
        trainRepository.save(train);
        repository.save(delayInfo);
        allocationService.reallocateOnDelay(train);
    }
}