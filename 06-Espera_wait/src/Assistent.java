import java.util.Random;

public class Assistent extends Thread {
    private String nom;
    private Esdeveniment esdeveniment;
    private Random random = new Random();

    public Assistent(String nom, Esdeveniment esdeveniment) {
        this.nom = nom;
        this.esdeveniment = esdeveniment;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public void run() {
        while (true) {
            if (random.nextInt(100) < 50) {
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }
            try {
                Thread.sleep(random.nextInt(1001));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}