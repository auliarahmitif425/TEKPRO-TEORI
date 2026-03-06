import java.util.List;
import java.util.Set;
import java.util.Map;

public class ContohImmutable {
    public static void main(String[] args) {

        List<String> mataKuliah = List.of("Algoritma", "Struktur Data", "Pemrograman Java");

        Set<String> bidangIlmu = Set.of("Informatika", "Matematika", "Sistem Informasi");

        Map<String, Integer> kodeMK = Map.of(
                "Algoritma", 101,
                "Struktur Data", 102,
                "Pemrograman Java", 103
        );

        System.out.println("\n==== Daftar Mata Kuliah: ====");
        System.out.println(mataKuliah);
        System.out.println("\n==== Bidang Ilmu: ====");
        System.out.println(bidangIlmu);
        System.out.println("\n==== Kode Mata Kuliah: ====");
        System.out.println(kodeMK);
    }
}