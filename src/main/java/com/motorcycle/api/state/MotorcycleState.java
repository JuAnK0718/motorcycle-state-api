package com.motorcycle.api.state;

public sealed interface MotorcycleState permits EngineOffState, IgnitionOnState, EngineRunningState {
    String turnKeyOn(Motorcycle context);
    String turnKeyOff(Motorcycle context);
    String startEngine(Motorcycle context);
    String stopEngine(Motorcycle context);
    String getStateName();
}