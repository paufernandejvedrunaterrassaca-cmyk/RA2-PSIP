import java.util.Random;

public class Filosof extends Thread {
    private int num;
    private String nom;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana = 0;
    private Random random = new Random();

    public Filosof(int num) {
        this.num = num;
        this.nom = "Fil" + num;
    }

    public int getNum() {
        return num;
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

    private void espera(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void alliberar(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    public void agafarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(nom + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            forquillaEsquerra.setPropietari(num);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(num);
                return true;
            }
            return false;
        }
    }

    public boolean agafarForquilles() {
        System.out.println(nom + " intenta agafar forquilla esquerra");
        agafarForquillaEsquerra();
        if (agafarForquillaDreta()) {
            System.out.println(nom + " té forquilles esq(" + forquillaEsquerra.getNum() + ") dreta(" + forquillaDreta.getNum() + ") i gana:" + gana);
            return true;
        }
        alliberar(forquillaEsquerra);
        return false;
    }

    public void dixarForquilles() {
        alliberar(forquillaDreta);
        alliberar(forquillaEsquerra);
    }

    public void menjar() {
        boolean haMenjat = false;
        while (!haMenjat) {
            if (agafarForquilles()) {
                System.out.println(nom + " menja");
                espera(1000, 2000);
                System.out.println(nom + " ha acabat de menjar");
                dixarForquilles();
                gana = 0;
                haMenjat = true;
            } else {
                gana++;
                espera(500, 1000);
            }
        }
    }

    public void pensar() {
        System.out.println(nom + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}