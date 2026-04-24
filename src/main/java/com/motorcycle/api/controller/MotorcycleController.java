package com.motorcycle.api.controller;

import com.motorcycle.api.service.MotorcycleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bike")
public class MotorcycleController {
    private final MotorcycleService service;

    public MotorcycleController(MotorcycleService service) {
        this.service = service;
    }

    @GetMapping("/status")
    public String status() { return service.getStatus(); }

    @GetMapping("/on")
    public String on() { return service.turnKeyOn(); }

    @GetMapping("/off")
    public String off() { return service.turnKeyOff(); }

    @GetMapping("/start")
    public String start() { return service.startEngine(); }

    @GetMapping("/stop")
    public String stop() { return service.stopEngine(); }
}