package decorators;

import devices.Device;

public class EnergySavingDecorator extends DeviceDecorator {

    public EnergySavingDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate() {
        wrappedDevice.operate();
        optimizePower();
    }

    private void optimizePower() {
        System.out.println("  + Energy Saving mode enabled for " + getDeviceName());
    }
}
