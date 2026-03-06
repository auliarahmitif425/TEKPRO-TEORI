import java.util.Vector;

public class ContohVector {
    public static void main(String[] args) {

        Vector<String> daftarBuku = new Vector<>();

        daftarBuku.add("Pemrograman Java");
        daftarBuku.add("Struktur Data");
        daftarBuku.add("Basis Data");

        System.out.println("\n==== Daftar Buku yang Dipinjam: ====");
        for (String buku : daftarBuku) {
            System.out.println(buku);
        }
    }
}