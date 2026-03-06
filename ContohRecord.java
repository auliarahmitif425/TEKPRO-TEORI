record Produk(String Produk, double harga, String kategori) {}

public class ContohRecord {
    public static void main(String[] args) {
        Produk p1 = new Produk("Laptop", 8500000, "Elektronik");
        Produk p2 = new Produk("Sepatu", 450000, "Fashion");
        
        System.out.println(p1);
        System.out.println(p2);
    }
}