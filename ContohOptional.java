import java.util.Optional;

public class ContohOptional {

    static Optional<String> cariBuku(String judul) {

        if(judul.equalsIgnoreCase("Dasar Pemrograman")) {
            return Optional.of("\nBuku Dasar Pemrograman tersedia");
        }

        return Optional.empty();
    }

    public static void main(String[] args) {

        Optional<String> hasil = cariBuku("Matematika");

        if(hasil.isPresent()) {
            System.out.println(hasil.get());
        } else {
            System.out.println("\n Buku tidak ditemukan");
        }
    }
}