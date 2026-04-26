package MODEL;

public class Lenovo extends AbstractLaptop implements Laptop {
  
    @Override

    public void powerOn() {
        is_power_on = true;
        System.out.println("Laptop is On - lenovo ThinkPad");
    }
    @Override
    public void powerOff() {
        is_power_on = false;
        System.out.println("Shutdown is process...");
    }
    @Override
    public void volumeUp() {
        if (is_power_on) {
            if (volume < MAX_VOL) {
                volume += 10;
            }
            System.out.println("volume:" + volume);
        }
    }
    
    @Override
    public void volumeDown() {
        if (is_power_on) {
            if (volume > MIN_VOL) {
                this.volume -= 10;
                }
                System.out.println("volume :" + volume);
            }
        }
    }