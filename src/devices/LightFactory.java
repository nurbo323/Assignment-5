package devices;

public class LightFactory implements DeviceFactory {
    @Override
    public Device createDevice() {
        return new Light("Factory Light");
    }
}
