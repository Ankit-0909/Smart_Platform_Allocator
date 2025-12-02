package com.example.smarttrain.service;

import com.example.smarttrain.entity.AllocationLog;
import com.example.smarttrain.repository.AllocationLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AllocationLogService {

    private final AllocationLogRepository repository;

    public AllocationLogService(AllocationLogRepository repository) {
        this.repository = repository;
    }

    public void log(String event, String details) {
        AllocationLog log = new AllocationLog();
        log.setEvent(event);
        log.setDetails(details);
        log.setTime(java.time.LocalDateTime.now());
        repository.save(log);
    }

    public List<AllocationLog> findAll() {
        return repository.findAll();
    }
}