package MODEL;

public abstract class AbstractLaptop {

    protected int volume = 50;
    protected boolean is_power_on;

    public abstract void powerOn();
    public abstract void powerOff();

    public int getVolume() {
        return volume;
    }
}