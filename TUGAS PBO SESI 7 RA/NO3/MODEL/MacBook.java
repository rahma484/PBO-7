package MODEL;

public class MacBook extends AbstractLaptop implements Laptop {

    public MacBook() {
        this.volume = 50;
    }

    @Override
    public void powerOn() {
        this.is_power_on = true;
        System.out.println("Laptop is On");
        System.out.println("MacBook");
    }

    @Override
    public void powerOff() {
        this.is_power_on = false;
        System.out.println("Shutdown is process...");
    }

    @Override
    public void volumeUp() {
        if (is_power_on){
            if(this.volume == MAX_VOL){
                System.out.println("volume is Full");
            }
            else{
                this.volume += 10;
                System.out.println("volume is :" + this.getVolume());
            }
        }
    }

    @Override
    public void volumeDown(){
        if(is_power_on){
            if(this.volume == MIN_VOL){
                System.out.println("volume is 0%");
            }
            else{
                this.volume -= 10;
                System.out.println("volume is :" + this.getVolume());
            }
        }
    }
    
    @Override
    public int getVolume(){
        return this.volume;
    }
}
