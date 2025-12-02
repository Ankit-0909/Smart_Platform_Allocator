package com.example.smarttrain.repository;

import com.example.smarttrain.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TrainRepository extends JpaRepository<Train, Long> {

    @Query("SELECT t FROM Train t ORDER BY t.priority DESC, t.arrivalTime ASC")
    List<Train> findAllSortedByPriorityAndArrival();
}