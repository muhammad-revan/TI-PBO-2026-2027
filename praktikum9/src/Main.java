public class Main {
    public static void main(String[] args) {

        BangunDatar[] daftarBangun = {
                new lingkaran("Lingkaran A", 7),
                new persegi("Persegi A", 10),
                new PersegiPanjang("Persegi Panjang A", 12, 8),
                new lingkaran("Lingkaran B", 3),
                new persegi("Persegi B", 6)
        };

        double totalLuas = 0;
        BangunDatar bangunTerbesar = daftarBangun[0];

        System.out.println("=== INFORMASI BANGUN DATAR ===");

        for (BangunDatar bangun : daftarBangun) {
            bangun.tampilkanInfo();

            totalLuas += bangun.hitungLuas();

            if (bangun.hitungLuas() > bangunTerbesar.hitungLuas()) {
                bangunTerbesar = bangun;
            }
        }

        System.out.println("=== HASIL PERHITUNGAN ===");

        System.out.printf("Total luas seluruh bangun : %.2f%n", totalLuas);

        System.out.println("Bangun dengan luas terbesar: "
                + bangunTerbesar.getNamaBangun());

        System.out.printf("Luas terbesar             : %.2f%n",
                bangunTerbesar.hitungLuas());
    }
}