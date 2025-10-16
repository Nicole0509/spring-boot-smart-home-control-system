package org.example.smarthomecontrolsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SmartHomeController {
//    private SmartDevice device;
    private List<SmartDevice> devices;

//    @Autowired
//    public  SmartHomeController(SmartDevice device) {
//        this.setDevice(device);
//    }

    private SmartHomeController(List<SmartDevice> devices) {
        this.devices = devices;
    }

    public void activateDevice(){
        for (SmartDevice device : devices) {
            device.turnOn();
        }

        System.out.println("All devices were activated successfully!");
    }

    public void deactivateDevice(){
        for (SmartDevice device : devices) {
            device.turnOff();
        }
        System.out.println("All devices were deactivated successfully!");
    }

    public void displayStatus(){
        for (SmartDevice device : devices) {
            System.out.println("Device Status: " + device.getStatus());
        }
    }

}
