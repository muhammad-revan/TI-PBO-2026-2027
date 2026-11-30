public class KartuKredit extends MetodePembayaran implements BisaCashback {
    private String bankPenerbit;

    public KartuKredit(String bankPenerbit) {
        super("Kartu Kredit (" + bankPenerbit + ")");
        this.bankPenerbit = bankPenerbit;
    }

    // Biaya admin 2% dari jumlah belanja
    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 0.02 * jumlah;
    }

    // Cashback 1% dari jumlah belanja
    @Override
    public double hitungCashback(double jumlah) {
        return 0.01 * jumlah;
    }
}