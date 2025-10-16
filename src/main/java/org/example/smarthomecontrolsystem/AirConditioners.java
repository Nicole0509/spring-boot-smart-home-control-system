package org.example.smarthomecontrolsystem;

import org.springframework.stereotype.Service;

@Service("airConditioners")
public class AirConditioners implements SmartDevice {
    private boolean isOn = false;

    @Override
    public boolean turnOn(){
        return this.isOn = true;
    }

    @Override
    public boolean turnOff() {
        this.isOn = false;
        return true;
    }

    @Override
    public String getStatus() {
        return "Air conditioners are "+ (isOn ? "ON" : "OFF");
    }
}
