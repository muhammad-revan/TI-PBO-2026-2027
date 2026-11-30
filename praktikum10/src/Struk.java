public class Struk implements Cetak {
    private String nomorTransaksi;
    private double totalBelanja;

    public Struk(String nomorTransaksi, double totalBelanja) {
        this.nomorTransaksi = nomorTransaksi;
        this.totalBelanja = totalBelanja;
    }

    @Override
    public void cetak() {
        System.out.println("--- STRUK PEMBAYARAN ---");
        System.out.println("No. Trx : " + nomorTransaksi);
        System.out.println("Total   : Rp " + totalBelanja);
    }
}