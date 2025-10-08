package inlupp1;

public abstract class Växt implements VäxtInterface{
    private final String namn;
    private final double höjd;

    public Växt(String namn, double höjd) {
        this.namn = namn;
        this.höjd = höjd > 0 ? höjd : 0; // minst 0
    }

    @Override
    public String getNamn() {
        return namn;
    }

    @Override
    public double getHöjd() {
        return höjd;
    }

    @Override
    public abstract String getTypNamn();

    @Override
    public abstract Vätska getVätska();

    @Override
    public abstract double vätskeBehov();

    @Override
    public String toString() {
        String text = getTypNamn() + " " + namn + ", ";
        if (höjd < 0.5) {
            text += (int)(höjd * 1000) + " cm hög";
        } else {
            text += String.format("%.1f", höjd) + " meter hög";
        }
        return text;
    }
}
