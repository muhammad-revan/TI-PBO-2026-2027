public class AkunPremium extends Akun{
    private double bataskredit;

    public AkunPremium(String username, double saldo, double bataskredit){
        super(username, saldo);
        this.bataskredit = bataskredit;
    }

    public void ceklimit(){
        System.out.println("Username : " + username );
        System.out.println("Saldo : " + saldo);
        System.out.println("bataskredit :" + bataskredit);

        if (saldo <= bataskredit){
            System.out.println("Masih dalam batas kredit");
        }
        else{
            System.out.println("Ditolak! Melewati batas kredit");
        }
    }
}