package adapters;

import devices.Device;
import legacy.OldLampSystem;

public class OldLampAdapter implements Device {
    private OldLampSystem oldLamp;

    public OldLampAdapter(OldLampSystem oldLamp) {
        this.oldLamp = oldLamp;
    }

    @Override
    public void operate() {
        // Адаптируем старый метод powerOn() к новому operate()
        oldLamp.powerOn();
    }

    @Override
    public String getDeviceName() {
        return "Adapted " + oldLamp.getLocation();
    }
}
