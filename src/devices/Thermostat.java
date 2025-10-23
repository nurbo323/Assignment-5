package devices;

public class Thermostat implements Device {
    private String name;

    public Thermostat() {
        this.name = "Basic Thermostat";
    }

    public Thermostat(String name) {
        this.name = name;
    }

    @Override
    public void operate() {
        System.out.println("🌡 " + name + ": Setting temperature to 22°C");
    }

    @Override
    public String getDeviceName() {
        return name;
    }
}
