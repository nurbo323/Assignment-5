import devices.*;
import decorators.*;
import facade.HomeAutomationFacade;

public class Main {
    public static void main(String[] args) {
        System.out.println("Smart Home Automation System \n");

        // Создаём базовые устройства
        Device light = new Light();
        Device musicSystem = new MusicSystem();
        Device thermostat = new Thermostat();
        Device securityCamera = new SecurityCamera();

        System.out.println("Testing Basic Devices");
        light.operate();
        musicSystem.operate();
        thermostat.operate();
        securityCamera.operate();

        // Добавляем декораторы
        System.out.println("\n Testing Decorated Devices");
        Device smartLight = new VoiceControlDecorator(
                new EnergySavingDecorator(new Light()));
        smartLight.operate();

        Device smartMusic = new RemoteAccessDecorator(
                new EnergySavingDecorator(new MusicSystem()));
        smartMusic.operate();

        Device smartThermostat = new VoiceControlDecorator(new Thermostat());
        Device smartCamera = new RemoteAccessDecorator(new SecurityCamera());

        // Cоздаём Facade с декорированными устройствами
        HomeAutomationFacade homeSystem = new HomeAutomationFacade(
                smartLight, smartMusic, smartThermostat, smartCamera
        );

        // Демонстрируем режимы
        homeSystem.startPartyMode();
        homeSystem.activateNightMode();
        homeSystem.leaveHome();

        System.out.println("Demo Complete");
    }
}
