package devices;

public class SmartLight implements Device {
    private final String name;
    private final int brightness;
    private final String color;
    private final boolean dimmable;

    // Private constructor - только через Builder
    private SmartLight(Builder builder) {
        this.name = builder.name;
        this.brightness = builder.brightness;
        this.color = builder.color;
        this.dimmable = builder.dimmable;
    }

    @Override
    public void operate() {
        System.out.println(" SmartLight [" + name + "]: " +
                brightness + "% brightness, " +
                color + " color" +
                (dimmable ? ", Dimmable" : ""));
    }

    @Override
    public String getDeviceName() {
        return name;
    }

    public static class Builder {
        private String name = "Smart Light";
        private int brightness = 100;
        private String color = "White";
        private boolean dimmable = false;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setBrightness(int brightness) {
            if (brightness < 0 || brightness > 100) {
                throw new IllegalArgumentException("Brightness must be 0-100");
            }
            this.brightness = brightness;
            return this;
        }

        public Builder setColor(String color) {
            this.color = color;
            return this;
        }

        public Builder setDimmable(boolean dimmable) {
            this.dimmable = dimmable;
            return this;
        }

        public SmartLight build() {
            return new SmartLight(this);
        }
    }
}
