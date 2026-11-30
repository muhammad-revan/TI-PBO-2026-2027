public abstract class MetodePembayaran {
    protected String namaMetode;

    // Constructor untuk menginisialisasi nama metode pembayaran
    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    // Abstract method: wajib diimplementasikan oleh setiap subclass
    public abstract double hitungBiayaAdmin(double jumlah);

    // Method biasa untuk menampilkan rincian pembayaran standar
    public void prosesPembayaran(double jumlah) {
        double admin = hitungBiayaAdmin(jumlah);
        double totalBayar = jumlah + admin;

        System.out.println("Metode Pembayaran : " + namaMetode);
        System.out.println("Jumlah Belanja    : Rp " + jumlah);
        System.out.println("Biaya Admin       : Rp " + admin);
        System.out.println("Total Dibayar     : Rp " + totalBayar);
    }
}