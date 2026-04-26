package Service;
import MODEL.Laptop;

public class LaptopUser {

    private final Laptop laptop;

    public LaptopUser (Laptop laptop) {
        this.laptop = laptop;
    }

    public void turnOnLaptop () {
        this.laptop.powerOn();
    }

    public void turnOffLaptop(){
        this.laptop.powerOff();
    }

    public void makeLaptopLouder(){
        this.laptop.volumeUp();
    }

    public void makeLaptopSilence(){
        this.laptop.volumeDown();
    }
}