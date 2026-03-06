import java.util.*;
public class ContohCollection {
    public static void main(String[] args) {
        // List
        List<String> mahasiswa = new ArrayList<>();
        mahasiswa.add("Aulia Rahmi"); //Berurutan sesuai abjad
        mahasiswa.add("Aulia Rahmi"); //Nama boleh duplikat
        mahasiswa.add("Kyla Khansa"); 
        // Set
        Set<String> nim = new HashSet<>();
        nim.add("251524001"); 
        nim.add("251524001"); // Ketika nim duplikasi maka data nim dan nama tidak akan masuk pada map
        nim.add("251524002"); 
        // Map
        Map<String, String> dataMahasiswa = new HashMap<>();
        dataMahasiswa.put("251524001", "Aulia Rahmi");
        dataMahasiswa.put("251524002", "Kyla Khansa");
        
        System.out.println("List Mahasiswa: " + mahasiswa);
        System.out.println("Set NIM: " + nim);
        System.out.println("Map Data Mahasiswa: " + dataMahasiswa);
    }
}

