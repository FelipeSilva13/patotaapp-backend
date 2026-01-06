package com.patotaapp.backend.controller;

import com.patotaapp.backend.dto.DashboardDTO;
import com.patotaapp.backend.service.JogoService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final JogoService jogoService;

    public DashboardController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping
    public DashboardDTO getDashboard() {
        return jogoService.getDashboardData();
    }
}
