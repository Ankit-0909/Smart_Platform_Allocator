package com.example.smarttrain.controller;

import com.example.smarttrain.entity.Platform;
import com.example.smarttrain.service.PlatformService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/platforms")
public class PlatformController {

    private static final Logger logger = LoggerFactory.getLogger(PlatformController.class);
    private final PlatformService platformService;

    public PlatformController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @GetMapping
    public String listPlatforms(Model model) {
        model.addAttribute("platforms", platformService.findAll());
        return "platforms";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("platform", new Platform());
        return "add-platform";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addPlatform(@Valid @ModelAttribute Platform platform, BindingResult result) {
        if (result.hasErrors()) {
            return "add-platform";
        }
        logger.info("Adding platform: {}", platform.getPlatformNumber());
        platformService.save(platform);
        return "redirect:/platforms";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("platform", platformService.findById(id));
        return "add-platform";
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editPlatform(@PathVariable Long id, @Valid @ModelAttribute Platform platform, BindingResult result) {
        if (result.hasErrors()) {
            return "add-platform";
        }
        platform.setId(id);
        logger.info("Editing platform ID: {}", id);
        platformService.save(platform);
        return "redirect:/platforms";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deletePlatform(@PathVariable Long id) {
        logger.info("Deleting platform ID: {}", id);
        platformService.deleteById(id);
        return "redirect:/platforms";
    }
}