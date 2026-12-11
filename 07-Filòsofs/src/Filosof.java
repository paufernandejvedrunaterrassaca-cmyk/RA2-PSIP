import java.util.Random;

public class Filosof extends Thread {
    private String nom;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana = 0;
    private Random random = new Random();

    public Filosof(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void dorm(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void menjar() {
        boolean haMenjat = false;
        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + nom + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + nom + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + nom + " menja");
                    dorm(1000, 2000);
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + nom + " ha acabat de menjar");
                    gana = 0;
                    haMenjat = true;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + nom + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + nom + " gana=" + gana);
                    dorm(500, 1000);
                }
            } else {
                gana++;
                System.out.println("Filòsof: " + nom + " gana=" + gana);
                dorm(500, 1000);
            }
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + nom + " pensant");
        dorm(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}