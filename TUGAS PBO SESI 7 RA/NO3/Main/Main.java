package Main;

import java.util.Scanner;
import java.util.ArrayList;

import MODEL.Laptop;
import MODEL.Lenovo;
import MODEL.MacBook;
import MODEL.Toshiba;

import Service.LaptopUser;
import Util.Box;

public class Main {
    
    public static void main(String[] args){

        try (Scanner input = new Scanner(System.in)) {

            Box<String> appStatus = new Box<>();
            appStatus.setData("Aplikasi Laptop Ready");
            System.out.println("Status: " + appStatus.getData());

            System.out.println("Pilih Laptop:");
            System.out.println("1. Lenovo");
            System.out.println("2. Toshiba");
            System.out.println("3. MacBook");
            System.out.print("Masukkan pilihan: ");
            
            int pilihan = input.nextInt();
            input.nextLine(); 
            
            Laptop thinkpad;

            switch (pilihan) {
                case 1:
                    thinkpad = new Lenovo();
                    break;
                case 2:
                    thinkpad = new Toshiba();
                    break;
                case 3:
                default:
                    thinkpad = new MacBook();
                    break;
            }
            
            ArrayList<Laptop> daftarLaptop = new ArrayList<>();
            daftarLaptop.add(thinkpad);

            System.out.println("Memulai sistem untuk: " + daftarLaptop.get(0).getClass().getSimpleName());
            
            LaptopUser andri = new LaptopUser(thinkpad);
            andri.turnOnLaptop();
            andri.makeLaptopLouder();
            andri.makeLaptopSilence();
            andri.turnOffLaptop();
            
            String perintah;
            
            System.out.println("\n=== MENU LAPTOP ===");
            System.out.println("ON = Nyalakan");
            System.out.println("OFF = Matikan");
            System.out.println("UP = Volume naik");
            System.out.println("DOWN = Volume turun");
            System.out.println("EXIT = Keluar");
            
            while (true) {
                System.out.print("\nMasukkan perintah: ");
                perintah = input.nextLine();
                
                if (perintah.equalsIgnoreCase("ON")) {
                    andri.turnOnLaptop();
                }
                else if (perintah.equalsIgnoreCase("OFF")) {
                    andri.turnOffLaptop();
                }
                else if (perintah.equalsIgnoreCase("UP")) {
                    andri.makeLaptopLouder();
                }
                else if (perintah.equalsIgnoreCase("DOWN")) {
                    andri.makeLaptopSilence();
                }
                else if (perintah.equalsIgnoreCase("EXIT")) {
                    System.out.println("program selesai.");
                    break;
                }
                else {
                    System.out.println("Perintah tidak dikenali");
                }
            }
        }
    }
}