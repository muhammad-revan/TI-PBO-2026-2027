public class EWallet extends MetodePembayaran implements BisaCashback {
    private String namaProvider;

    public EWallet(String namaProvider) {
        super("E-Wallet (" + namaProvider + ")");
        this.namaProvider = namaProvider;
    }

    // Biaya admin tetap sebesar Rp 1.000
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;
    }

    // Cashback 5% dari jumlah belanja, dengan batas maksimal Rp 20.000
    @Override
    public double hitungCashback(double jumlah) {
        double cashback = 0.05 * jumlah;
        if (cashback > 20000) {
            return 20000;
        }
        return cashback;
    }
}