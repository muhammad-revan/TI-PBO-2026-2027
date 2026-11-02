public class pegawai{
    protected  String nama;
    protected  String nip;
    protected double gajipokok;

    public pegawai(String nama,String nip,double gajipokok){
        System . out . println ( "1. Constructor Pegawai dijalankan" );
        this.nama=nama;
        this.nip=nip;
        this.gajipokok=gajipokok;
    }

    public void tampilkandata(){
        System.out.println("Nama:"+nama);
        System.out.println("NIP:"+nip);
        System.out.println("Gaji Pokok:"+gajipokok);
    }
}