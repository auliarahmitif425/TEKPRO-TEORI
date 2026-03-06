import java.util.Queue;
import java.util.LinkedList;
import java.util.Deque;
import java.util.ArrayDeque;

public class AntrianServis {
    public static void main(String[] args) {

        // Queue untuk antrian normal
        Queue<String> antrianNormal = new LinkedList<>();

        antrianNormal.add("Pelanggan A");
        antrianNormal.add("Pelanggan B");
        antrianNormal.add("Pelanggan C");

        System.out.println("\n==== Antrian Normal: ====");
        System.out.println(antrianNormal);

        // Deque untuk antrian yang lebih fleksibel
        Deque<String> antrianServis = new ArrayDeque<>();

        antrianServis.addLast("Servis Laptop");
        antrianServis.addLast("Servis Printer");
        antrianServis.addLast("Servis Keyboard");

        // pelanggan prioritas
        antrianServis.addFirst("Servis Prioritas");

        System.out.println("\n==== Antrian Servis: ====");
        System.out.println(antrianServis);

        // proses antrian
        String diproses = antrianServis.removeFirst();
        System.out.println("\nYang sedang diproses: " + diproses);
    }
}
