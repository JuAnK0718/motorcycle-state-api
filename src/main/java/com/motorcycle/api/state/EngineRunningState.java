package com.motorcycle.api.state;

public final class EngineRunningState implements MotorcycleState {
    @Override
    public String turnKeyOn(Motorcycle context) { return "⚠️ Ya estás en marcha."; }

    @Override
    public String turnKeyOff(Motorcycle context) {
        context.setState(new EngineOffState());
        return "🛑 Motor apagado de emergencia por llave.";
    }

    @Override
    public String startEngine(Motorcycle context) {
        return "❌ ¡Cuidado! El motor ya está encendido, dañarás el arranque.";
    }

    @Override
    public String stopEngine(Motorcycle context) {
        context.setState(new IgnitionOnState());
        return "✅ Motor apagado correctamente. Luces encendidas.";
    }

    @Override
    public String getStateName() { return "MOTOR CORRIENDO"; }
}