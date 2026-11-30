public class Tunai extends MetodePembayaran {
    public Tunai() {
        super("Tunai (Cash)");
    }

    // Pembayaran tunai bebas biaya admin
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 0;
    }
}