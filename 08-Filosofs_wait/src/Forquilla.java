public class Forquilla {
    public static final int LLIURE = -1;
    private int num;
    private int propietari;

    public Forquilla(int num) {
        this.num = num;
        this.propietari = LLIURE;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getPropietari() {
        return propietari;
    }

    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }
}