public class Manager extends pegawai {
    private double tunjanganjabatan;

    public Manager(String nama, String nip, double gajipokok, double tunjanganjabatan) {
        super(nama, nip, gajipokok); //panggil constructor pegawai
        System.out.println("2. Constructor Manager dijalankan");
        this.tunjanganjabatan = tunjanganjabatan;
    }
    public void tampilkanRingkasan() {
        System.out.println("Manager: " + nama); // ERROR jika private
    }

}
