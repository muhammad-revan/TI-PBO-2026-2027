public class Manager extends pegawai{
    private double tunjanganjabatan;

    public Manager(String nama,String nip,double gajipokok,double tunjanganjabatan){
        super(nama,nip,gajipokok); //panggil constructor pegawai

        this.tunjanganjabatan=tunjanganjabatan;
    }

}
