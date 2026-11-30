public class Jeep extends Kendaraan implements BisaOffroad {

    public Jeep(String merek) {
        super(merek);
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        return hari * 500000;
    }

    @Override
    public void jelajahoffroad() {
        System.out.println(merek + " melibas jalur offroad berat dengan 4WD!");
    }
}