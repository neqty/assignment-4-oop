package org.example.sportsclub.controller;

import org.example.sportsclub.dto.AthleteDetailsDTO;
import org.example.sportsclub.entity.Athlete;
import org.example.sportsclub.repo.AthleteRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/athletes")
public class AthleteController {

    private final AthleteRepository repo;

    public AthleteController(AthleteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Athlete> getAll() {
        return repo.findAll();
    }

    @GetMapping("/details")
    public List<AthleteDetailsDTO> getDetails() {
        return repo.findAthleteDetails();
    }
}
