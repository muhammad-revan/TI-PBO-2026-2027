public class PenggajianDemo {
    public static void main(String[] args){
        pegawai[] daftarPegawai = {
                new Manager("Budi","MOO1",3000000,1000000),
                new Staff("Siti","SOO1",2000000,500000),
                new Staff ( "Andi" , "S002" , 2000000 , 300000 ),
                new Direktur("revan","D001",5000000,1000000,7000000)
        };
        double totalgaji = 0;
        for(pegawai pg :daftarPegawai){
            double gaji =pg.HitungGaji();
            System.out.println(pg.nama+":"+ gaji);
            totalgaji+=gaji;
        }
        System.out.println("total gaji:"+totalgaji);
    }
}
