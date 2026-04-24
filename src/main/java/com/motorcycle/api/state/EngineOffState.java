package com.motorcycle.api.state;

public final class EngineOffState implements MotorcycleState {
    @Override
    public String turnKeyOn(Motorcycle context) {
        context.setState(new IgnitionOnState());
        return "✅ Llave en ON. Tablero de la Suzuki encendido.";
    }

    @Override
    public String turnKeyOff(Motorcycle context) {
        return "⚠️ La llave ya está en OFF.";
    }

    @Override
    public String startEngine(Motorcycle context) {
        return "❌ Error: Pasa la llave primero.";
    }

    @Override
    public String stopEngine(Motorcycle context) {
        return "⚠️ El motor ya está apagado.";
    }

    @Override
    public String getStateName() { return "APAGADA"; }
}