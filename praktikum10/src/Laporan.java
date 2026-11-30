public class Laporan implements Cetak {
    private String judul;
    private String periode;

    public Laporan(String judul, String periode) {
        this.judul = judul;
        this.periode = periode;
    }

    @Override
    public void cetak() {
        System.out.println("=== MENCETAK LAPORAN ===");
        System.out.println("Judul   : " + judul);
        System.out.println("Periode : " + periode);
    }
}