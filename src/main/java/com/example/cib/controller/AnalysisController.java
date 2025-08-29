package com.example.cib.controller;

import com.example.cib.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AnalysisController {
    @Autowired
    private DataService dataService;

    @GetMapping("/clients")
    public List getAllClients() {
        return dataService.getAllClients();
    }

    @GetMapping("/clients/{id}/analysis")
    public Map getClientAnalysis(@PathVariable("id") String clientId) {
        return dataService.analyzeClient(clientId);
    }
}