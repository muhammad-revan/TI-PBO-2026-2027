public class BangunDemo {
    public static void main(String[] args) {
        // Baris di bawah ini akan error jika di-uncomment:
        // BangunDatar umum = new BangunDatar("Bangun Umum");

        BangunDatar[] daftar = {
                new persegi(5),
                new PersegiPanjang(6, 4),
                new lingkaran(7)
        };

        for (BangunDatar b : daftar) {
            b.tampilkanInfo();
            System.out.println("---");
        }
    }
}