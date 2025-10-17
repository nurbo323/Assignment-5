package devices;

public class SecurityCamera implements Device {
    @Override
    public void operate() {
        System.out.println("Security Camera: Recording enabled");
    }
}
