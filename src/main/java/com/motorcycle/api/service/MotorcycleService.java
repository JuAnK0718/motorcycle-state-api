package com.motorcycle.api.service;

import com.motorcycle.api.state.Motorcycle;
import org.springframework.stereotype.Service;

@Service
public class MotorcycleService {
    private final Motorcycle myBike = new Motorcycle();

    public String turnKeyOn() { return myBike.turnKeyOn(); }
    public String turnKeyOff() { return myBike.turnKeyOff(); }
    public String startEngine() { return myBike.startEngine(); }
    public String stopEngine() { return myBike.stopEngine(); }
    public String getStatus() { return "Estado: " + myBike.getCurrentStateName(); }
}