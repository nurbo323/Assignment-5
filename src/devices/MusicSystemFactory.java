package devices;

public class MusicSystemFactory implements DeviceFactory {
    @Override
    public Device createDevice() {
        return new MusicSystem("Factory Music System");
    }
}
