public class lingkaran extends BangunDatar {
    private double radius;

    public lingkaran(String namaBangun, double radius) {
        super(namaBangun);
        this.radius = radius;
    }

    @Override
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }

    @Override
    public double hitungKeliling() {
        return 2 * Math.PI * radius;
    }
}