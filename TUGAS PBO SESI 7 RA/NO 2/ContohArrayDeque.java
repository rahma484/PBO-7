import java.util.ArrayDeque;

public class ContohArrayDeque {
    public static void main (String[] args) {

        ArrayDeque<String> antrian = new ArrayDeque<>();

        antrian.add("Rahma");
        antrian.add("Aulia");
        antrian.add("Mardiah"); 

        System.out.println("Antrian pertama: " + antrian.peek());

        antrian.poll();

        System.out.println("Antrian selanjutnya:");
        for (String a: antrian) {
            System.out.println(a);
        }
    }
}