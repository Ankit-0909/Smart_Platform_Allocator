package com.example.smarttrain.repository;

import com.example.smarttrain.entity.AllocationLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllocationLogRepository extends JpaRepository<AllocationLog, Long> {
}