package com.bridgelabz.controllers;

import com.bridgelabz.entities.Lab;
import com.bridgelabz.services.LabService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/labs")
public class LabController {

    private final LabService labService;

    public LabController(LabService labService) {
        this.labService = labService;
    }

    @GetMapping
    public List<Lab> getLabs() {
        return labService.getAllLabs();
    }
}
