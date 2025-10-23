package devices;

public class ThermostatFactory implements DeviceFactory {
    @Override
    public Device createDevice() {
        return new Thermostat("Factory Thermostat");
    }
}
