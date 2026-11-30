public class CetakDemo {
    public static void main(String[] args) {
        Cetak[] antreanCetak = {
                new Laporan("Laporan Keuangan Bulanan", "November 2026"),
                new Struk("TRX-001", 150000),
                new Struk("TRX-002", 75000)
        };

        for (Cetak item : antreanCetak) {
            item.cetak();
            System.out.println();
        }
    }
}