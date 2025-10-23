package devices;

public class SecurityCamera implements Device {
    private String name;

    public SecurityCamera() {
        this.name = "Basic Security Camera";
    }

    public SecurityCamera(String name) {
        this.name = name;
    }

    @Override
    public void operate() {
        System.out.println("📹 " + name + ": Recording enabled");
    }

    @Override
    public String getDeviceName() {
        return name;
    }
}
