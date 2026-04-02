package com.plmonitoring.controller;

import com.plmonitoring.dto.PortfolioResponseDTO;
import com.plmonitoring.service.PortfolioMonitoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {

    @Autowired
    private PortfolioMonitoringService portfolioMonitoringService;

    @GetMapping("/positions")
    public ResponseEntity<List<PortfolioResponseDTO>> getAllPositions() {
        try {
            List<PortfolioResponseDTO> positions = portfolioMonitoringService.fetchAllPositionsWithPrices();
            return ResponseEntity.ok(positions);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/refresh")
    public ResponseEntity<String> refreshPrices() {
        try {
            portfolioMonitoringService.executePythonScraper();
            return ResponseEntity.ok("Prices refreshed successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Backend is live!");
    }
}