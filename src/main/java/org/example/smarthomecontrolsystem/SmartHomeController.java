package org.example.smarthomecontrolsystem;

import org.springframework.stereotype.Service;

@Service
public class SmartHomeController {
    private SmartDevice device;

    public  SmartHomeController(SmartDevice device) {
        this.setDevice(device);
    }

    public void activateDevice(){;
        System.out.println("Device activated : " + device.turnOn());
    }

    public void deactivateDevice(){
        System.out.println("Device deactivated : " + device.turnOff());
    }

    public void displayStatus(){
        System.out.println("Device Status: " + device.getStatus());
    }

    public void setDevice(SmartDevice device) {
        this.device = device;
    }
}
