package com.example.smarttrain.repository;

import com.example.smarttrain.entity.DelayInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DelayInfoRepository extends JpaRepository<DelayInfo, Long> {
}