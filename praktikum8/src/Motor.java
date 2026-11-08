public class Motor extends Kendaraan {
    private String jenismotor;

    public Motor(String merek, double kecepatanmaks, String jenismotor) {
        super(merek, kecepatanmaks);
        this.jenismotor = jenismotor;

    }

    public void tampilkandata() {
        System.out.println("merek:" +merek);
        System.out.println("kecepatanMaks:" +kecepatanMaks);
        System.out.println("jenismotor:" +jenismotor);
    }
}
