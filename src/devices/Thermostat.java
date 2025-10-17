package devices;

public class Thermostat implements Device {
    @Override
    public void operate() {
        System.out.println("Thermostat: Setting temperature to 22°C");
    }
}
