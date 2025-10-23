package devices;

public class SecurityCameraFactory implements DeviceFactory {
    @Override
    public Device createDevice() {
        return new SecurityCamera("Factory Security Camera");
    }
}
