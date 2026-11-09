public class Staff extends pegawai {
    private double tunjanganKinerja;

    public Staff(String nama, String nip, double gajiPokok,
                 double tunjanganKinerja) {
        super(nama, nip, gajiPokok); // panggil constructor Pegawai
        this.tunjanganKinerja = tunjanganKinerja;
    }

    // Getter karena tunjanganKinerja bersifat private
    public double getTunjanganKinerja() {
        return tunjanganKinerja;
    }
    @Override
    public double HitungGaji(){
        return gajiPokok +tunjanganKinerja;
    }
}