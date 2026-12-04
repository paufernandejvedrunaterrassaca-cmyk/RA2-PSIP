public class Associació {
    
    private int numSocis = 1000;
    private Soci[] socis;

    public Associació() {
        socis = new Soci[numSocis];
        Compte compte = Compte.getInstancia();
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci(compte);
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci soci : socis) {
            soci.start();
        }
    }

    public void esperaPeriodeDeSocis() {
        for (Soci soci : socis) {
            try {
                soci.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void mostraBalancComptes() {
        System.out.println(String.format("Saldo: %.2f", Compte.getInstancia().getSaldo()));
    }

    public static void main(String[] args) {
        Associació associació = new Associació();
        associació.iniciaCompteTempsSocis();
        associació.esperaPeriodeDeSocis();
        associació.mostraBalancComptes();
    }
}
