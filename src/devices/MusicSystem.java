package devices;

public class MusicSystem implements Device {
    private String name;

    public MusicSystem() {
        this.name = "Basic Music System";
    }

    public MusicSystem(String name) {
        this.name = name;
    }

    @Override
    public void operate() {
        System.out.println(" " + name + ": Playing music");
    }

    @Override
    public String getDeviceName() {
        return name;
    }
}
