import java.util.concurrent.ConcurrentHashMap;

public class ContohConcurrent {

    public static void main(String[] args) {

        ConcurrentHashMap<String, Integer> stokBarang = new ConcurrentHashMap<>();

        stokBarang.put("Keyboard", 10);
        stokBarang.put("Mouse", 15);
        stokBarang.put("Monitor", 5);

        System.out.println("\n==== Data Stok Barang: ====");
        stokBarang.forEach((barang, jumlah) ->
                System.out.println(barang + " : " + jumlah));
    }
}