package com.motorcycle.api.state;

public class Motorcycle {
    private MotorcycleState currentState;

    public Motorcycle() {
        this.currentState = new EngineOffState();
    }

    public void setState(MotorcycleState state) {
        this.currentState = state;
    }

    public String turnKeyOn() { return currentState.turnKeyOn(this); }
    public String turnKeyOff() { return currentState.turnKeyOff(this); }
    public String startEngine() { return currentState.startEngine(this); }
    public String stopEngine() { return currentState.stopEngine(this); }
    public String getCurrentStateName() { return currentState.getStateName(); }
}