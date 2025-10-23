package legacy;

public class OldLampSystem {
    private String location;

    public OldLampSystem(String location) {
        this.location = location;
    }

    // Старый интерфейс - другие названия методов
    public void powerOn() {
        System.out.println(" Old Lamp System [" + location + "]: Power ON");
    }

    public void powerOff() {
        System.out.println(" Old Lamp System [" + location + "]: Power OFF");
    }

    public String getLocation() {
        return location;
    }
}
