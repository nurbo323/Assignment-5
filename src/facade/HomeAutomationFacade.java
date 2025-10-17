package facade;

import devices.Device;
import java.util.List;

public class HomeAutomationFacade {
    private Device light;
    private Device musicSystem;
    private Device thermostat;
    private Device securityCamera;

    public HomeAutomationFacade(Device light, Device musicSystem,
                                Device thermostat, Device securityCamera) {
        this.light = light;
        this.musicSystem = musicSystem;
        this.thermostat = thermostat;
        this.securityCamera = securityCamera;
    }

    public void startPartyMode() {
        System.out.println("\n PARTY MODE ACTIVATED");
        light.operate();
        musicSystem.operate();
        System.out.println("Party mode: Lights dimmed, music at high volume!\n");
    }

    public void activateNightMode() {
        System.out.println("\n NIGHT MODE ACTIVATED");
        System.out.println(" Light: Turning OFF");
        System.out.println(" Thermostat: Eco mode enabled");
        securityCamera.operate();
        System.out.println("Night mode: All set for sleep!\n");
    }

    public void leaveHome() {
        System.out.println("\n LEAVING HOME MODE");
        System.out.println(" Light: Turning OFF");
        System.out.println(" Music System: Stopped");
        System.out.println("️ Thermostat: Turning OFF");
        securityCamera.operate();
        System.out.println("All devices secured. Have a safe trip!\n");
    }
}
