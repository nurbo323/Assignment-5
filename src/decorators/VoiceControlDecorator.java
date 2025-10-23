package decorators;

import devices.Device;

public class VoiceControlDecorator extends DeviceDecorator {

    public VoiceControlDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate() {
        wrappedDevice.operate();
        addVoiceControl();
    }

    private void addVoiceControl() {
        System.out.println("  + Voice Control activated for " + getDeviceName());
    }
}
