package decorators;

import devices.Device;

public abstract class DeviceDecorator implements Device {
    protected Device wrappedDevice;

    public DeviceDecorator(Device device) {
        this.wrappedDevice = device;
    }

    @Override
    public void operate() {
        wrappedDevice.operate();
    }

    @Override
    public String getDeviceName() {
        return wrappedDevice.getDeviceName();
    }
}
