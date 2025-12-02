package com.example.smarttrain.service;

import com.example.smarttrain.entity.Platform;
import com.example.smarttrain.repository.PlatformRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlatformService {

    private final PlatformRepository repository;

    public PlatformService(PlatformRepository repository) {
        this.repository = repository;
    }

    public List<Platform> findAll() {
        return repository.findAll();
    }

    public Optional<Platform> findById(Long id) {
        return repository.findById(id);
    }

    public void save(Platform platform) {
        repository.save(platform);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}