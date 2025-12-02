package com.example.smarttrain.service;

import com.example.smarttrain.entity.Train;
import com.example.smarttrain.repository.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainService {

    private final TrainRepository repository;
    private final AllocationService allocationService;

    public TrainService(TrainRepository repository, AllocationService allocationService) {
        this.repository = repository;
        this.allocationService = allocationService;
    }

    public List<Train> findAll() {
        return repository.findAll();
    }

    public Optional<Train> findById(Long id) {
        return repository.findById(id);
    }

    public void save(Train train) {
        repository.save(train);
    }

    public void saveAndAllocate(Train train) {
        save(train);
        allocationService.allocateTrain(train);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}