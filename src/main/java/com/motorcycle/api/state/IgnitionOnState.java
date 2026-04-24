package com.motorcycle.api.state;

public final class IgnitionOnState implements MotorcycleState {
    @Override
    public String turnKeyOn(Motorcycle context) { return "⚠️ Ya tienes el contacto abierto."; }

    @Override
    public String turnKeyOff(Motorcycle context) {
        context.setState(new EngineOffState());
        return "✅ Llave en OFF. Sistema eléctrico cerrado.";
    }

    @Override
    public String startEngine(Motorcycle context) {
        context.setState(new EngineRunningState());
        return "🏍️ ¡Brummm! Motor 2 tiempos en marcha.";
    }

    @Override
    public String stopEngine(Motorcycle context) { return "⚠️ El motor no ha arrancado todavía."; }

    @Override
    public String getStateName() { return "EN CONTACTO"; }
}