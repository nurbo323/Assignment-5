package decorators;

import devices.Device;

public class RemoteAccessDecorator extends DeviceDecorator {

    public RemoteAccessDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate() {
        wrappedDevice.operate();
        enableRemoteAccess();
    }

    private void enableRemoteAccess() {
        System.out.println("  + Remote Access enabled for " + getDeviceName());
    }
}
