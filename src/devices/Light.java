package devices;

public class Light implements Device {
    private String name;

    public Light() {
        this.name = "Basic Light";
    }

    public Light(String name) {
        this.name = name;
    }

    @Override
    public void operate() {
        System.out.println(" " + name + ": Turning ON");
    }

    @Override
    public String getDeviceName() {
        return name;
    }
}
