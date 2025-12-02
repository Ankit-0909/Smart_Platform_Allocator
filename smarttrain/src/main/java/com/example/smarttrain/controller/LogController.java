package com.example.smarttrain.controller;

import com.example.smarttrain.service.AllocationLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/logs")
public class LogController {

    private final AllocationLogService logService;

    public LogController(AllocationLogService logService) {
        this.logService = logService;
    }

    @GetMapping
    public String listLogs(Model model) {
        model.addAttribute("logs", logService.findAll());
        return "logs";
    }
}