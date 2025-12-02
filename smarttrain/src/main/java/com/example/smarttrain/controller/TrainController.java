package com.example.smarttrain.controller;

import com.example.smarttrain.entity.Train;
import com.example.smarttrain.service.TrainService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/trains")
public class TrainController {

    private static final Logger logger = LoggerFactory.getLogger(TrainController.class);
    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping
    public String listTrains(Model model) {
        model.addAttribute("trains", trainService.findAll());
        return "trains";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("train", new Train());
        return "add-train";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addTrain(@Valid @ModelAttribute Train train, BindingResult result) {
        if (result.hasErrors()) {
            return "add-train";
        }
        logger.info("Adding train: {}", train.getName());
        trainService.saveAndAllocate(train);
        return "redirect:/trains";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("train", trainService.findById(id));
        return "add-train";
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editTrain(@PathVariable Long id, @Valid @ModelAttribute Train train, BindingResult result) {
        if (result.hasErrors()) {
            return "add-train";
        }
        train.setId(id);
        logger.info("Editing train ID: {}", id);
        trainService.saveAndAllocate(train);
        return "redirect:/trains";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteTrain(@PathVariable Long id) {
        logger.info("Deleting train ID: {}", id);
        trainService.deleteById(id);
        return "redirect:/trains";
    }
}