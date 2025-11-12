package com.example.accident;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/accidents")
public class AccidentController {

    @Autowired
    private AccidentRepository repo;

    @PostMapping
    public String reportAccident(@RequestParam double lat, @RequestParam double lng) {
        Accident acc = new Accident(lat, lng, LocalDateTime.now());
        repo.save(acc);
        return "Reported";
    }

    @GetMapping
    public List<Accident> getAll() {
        return repo.findAll();
    }
}
