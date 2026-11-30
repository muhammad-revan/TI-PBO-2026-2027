import java.util.Scanner;

public class SistemPembayaranDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nominal belanja (di bawah 10 juta): Rp ");
        double nominalBelanja = input.nextDouble();
        System.out.println("==========================================");

        // Array bertipe abstract class berisi minimal 4 object campuran subclass
        MetodePembayaran[] daftarMetode = {
                new Tunai(),
                new KartuKredit("BCA"),
                new EWallet("GoPay"),
                new EWallet("OVO")
        };

        MetodePembayaran metodeTermurah = null;
        double totalBersihTerkecil = Double.MAX_VALUE;

        // Satu perulangan untuk memproses pembayaran, mengecek cashback, dan mencari total bersih terkecil
        for (MetodePembayaran mp : daftarMetode) {
            mp.prosesPembayaran(nominalBelanja);

            double admin = mp.hitungBiayaAdmin(nominalBelanja);
            double cashback = 0;

            // Cek apakah metode ini mengimplementasikan interface BisaCashback
            if (mp instanceof BisaCashback) {
                BisaCashback bc = (BisaCashback) mp;
                cashback = bc.hitungCashback(nominalBelanja);
                System.out.println("Cashback Didapat  : Rp " + cashback);
            }

            // Hitung total bersih: jumlah + admin - cashback
            double totalBersih = nominalBelanja + admin - cashback;
            System.out.println("Total Bersih      : Rp " + totalBersih);
            System.out.println("------------------------------------------");

            // Simpan metode dengan total bersih paling kecil
            if (totalBersih < totalBersihTerkecil) {
                totalBersihTerkecil = totalBersih;
                metodeTermurah = mp;
            }
        }

        // Menampilkan rekomendasi metode pembayaran paling hemat
        if (metodeTermurah != null) {
            System.out.println("REKOMENDASI TERHEMAT:");
            System.out.println("Metode dengan total bersih terkecil adalah " + metodeTermurah.namaMetode);
            System.out.println("Dengan total bersih sebesar: Rp " + totalBersihTerkecil);
        }

        input.close();
    }
}