package org.example.smarthomecontrolsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SmartHomeControlSystemApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SmartHomeControlSystemApplication.class, args);
        var smartHomeController = context.getBean(SmartHomeController.class);

        smartHomeController.activateDevice();
        smartHomeController.displayStatus();

        smartHomeController.deactivateDevice();
        smartHomeController.displayStatus();

        smartHomeController.setDevice(new SecurityCamera());
        smartHomeController.displayStatus();
        smartHomeController.activateDevice();
        smartHomeController.displayStatus();

        smartHomeController.setDevice(new AirConditioners());
        smartHomeController.displayStatus();
    }

}
