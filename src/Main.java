import devices.*;
import decorators.*;
import facade.HomeAutomationFacade;
import adapters.OldLampAdapter;
import legacy.OldLampSystem;

public class Main {
    public static void main(String[] args) {
        // Factory Method
        DeviceFactory lightFactory = new LightFactory();
        Device factoryLight = lightFactory.createDevice();
        factoryLight.operate();

        DeviceFactory musicFactory = new MusicSystemFactory();
        Device factoryMusic = musicFactory.createDevice();
        factoryMusic.operate();

        // Builder Pattern
        Device smartLight = new SmartLight.Builder()
                .setName("Bedroom Smart Light")
                .setBrightness(60)
                .setColor("Warm White")
                .setDimmable(true)
                .build();
        smartLight.operate();

        // Decorator Pattern
        Device decoratedLight = new VoiceControlDecorator(
                new EnergySavingDecorator(smartLight)
        );
        decoratedLight.operate();

        // Adapter Pattern
        OldLampSystem legacyLamp = new OldLampSystem("Basement");
        Device adaptedLamp = new OldLampAdapter(legacyLamp);
        adaptedLamp.operate();

        // Facade Pattern
        Device thermostat = new ThermostatFactory().createDevice();
        Device camera = new SecurityCameraFactory().createDevice();

        HomeAutomationFacade homeSystem = new HomeAutomationFacade(
                decoratedLight, factoryMusic, thermostat, camera
        );

        homeSystem.morningRoutine();
        homeSystem.startPartyMode();
        homeSystem.activateNightMode();
        homeSystem.leaveHome();
    }
}
