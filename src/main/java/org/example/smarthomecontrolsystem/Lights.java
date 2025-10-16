package org.example.smarthomecontrolsystem;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("lights")
@Primary
public class Lights implements SmartDevice {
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
        return "The Lights are "+ (isOn ? "ON" : "OFF");
    }
}
