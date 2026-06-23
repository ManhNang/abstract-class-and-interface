public abstract class HardwareDevice {
    String id;
    double voltage;
    double temperature;

    public HardwareDevice(String id, double voltage, double temperature) {
        this.id = id;
        this.voltage = voltage;
        this.temperature = temperature;
    }

    public abstract void monitorEnergy();
}
