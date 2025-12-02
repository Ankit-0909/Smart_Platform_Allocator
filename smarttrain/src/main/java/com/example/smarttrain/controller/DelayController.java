package com.example.smarttrain.controller;

import com.example.smarttrain.entity.DelayInfo;
import com.example.smarttrain.service.DelayService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/delays")
public class DelayController {

    private static final Logger logger = LoggerFactory.getLogger(DelayController.class);
    private final DelayService delayService;

    public DelayController(DelayService delayService) {
        this.delayService = delayService;
    }

    @GetMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String showUpdateDelayForm(Model model) {
        model.addAttribute("delayInfo", new DelayInfo());
        return "update-delay";
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateDelay(@Valid @ModelAttribute DelayInfo delayInfo, BindingResult result) {
        if (result.hasErrors()) {
            return "update-delay";
        }
        logger.info("Updating delay for train ID: {}", delayInfo.getTrainId());
        delayService.updateDelay(delayInfo);
        return "redirect:/dashboard";
    }
}