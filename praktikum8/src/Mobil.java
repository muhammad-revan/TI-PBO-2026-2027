public class Mobil extends Kendaraan {
    private int jumlahpintu;
    public Mobil(String merek,double kecepatanmaks,int jumlahpintu){
        super(merek,kecepatanmaks);
        this.jumlahpintu=jumlahpintu;

    }
    public void tampilkaninfo(){
        System.out.println("merek:"+merek);
        System.out.println("kecepatan maksimal :"+kecepatanMaks);
    }

}
