public class pinguin extends Hewan implements BisaBerenang {
    public pinguin(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": Kwaak kwaak!");
    }

    @Override
    public void berenang() {
        System.out.println(nama + " menyelam dan berenang cepat di air dingin");
    }
}