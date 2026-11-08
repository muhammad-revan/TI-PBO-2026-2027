public class MainHewan {

    public static void main(String[] args){
        Kucing kc = new Kucing("kucing");
        Anjing ajg =new Anjing("anjing");


        kc.bersuara();
        System.out.println("nama:"+kc.nama);
        System.out.println("nama:"+ajg.nama);

    }

}
