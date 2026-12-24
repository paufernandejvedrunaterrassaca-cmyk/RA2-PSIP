import java.util.Random;

public class Filosof extends Thread {
    private String nom;
    private long iniciGana;
    private long fiGana;
    private int gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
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

    private void espera() {
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(nom + " té forquilles esq(" + forquillaEsquerra.getNum() + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    public void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(nom + " deixa les forquilles");
    }

    public int calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (int) ((fiGana - iniciGana) / 1000);
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(nom + " menja amb gana " + calcularGana());
        espera();
        resetGana();
        System.out.println(nom + " ha acabat de menjar");
        dixarForquilles();
    }

    public void pensar() {
        iniciGana = System.currentTimeMillis();
        System.out.println(nom + " pensant");
        espera();
    }

    @Override
    public void run() {
        resetGana();
        while (true) {
            menjar();
            pensar();
        }
    }
}   