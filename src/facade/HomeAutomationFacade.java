package facade;

import devices.Device;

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
        System.out.println(" Party atmosphere ready! Lights set, music playing!");
        System.out.println("\n");
    }

    public void activateNightMode() {
        System.out.println("\n NIGHT MODE ACTIVATED");
        System.out.println(" Turning off lights...");
        System.out.println("🌡 Setting thermostat to eco mode...");
        securityCamera.operate();
        System.out.println(" Good night! Security active, sleep well!");
        System.out.println("\n");
    }

    public void leaveHome() {
        System.out.println("\n LEAVING HOME MODE");
        System.out.println(" Turning off all lights...");
        System.out.println(" Stopping music...");
        System.out.println("🌡 Setting thermostat to away mode...");
        securityCamera.operate();
        System.out.println(" All secured! Have a safe trip!");
        System.out.println("\n");
    }

    public void morningRoutine() {
        System.out.println("\n☀ MORNING ROUTINE");
        light.operate();
        musicSystem.operate();
        thermostat.operate();
        System.out.println("Good morning! Everything ready for a great day!");
        System.out.println("\n");
    }
}
