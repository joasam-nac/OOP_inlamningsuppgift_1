package inlupp1;

public abstract class Växt implements VäxtInterface{
    private final String namn;
    private final double höjd;

    public Växt(String namn, double höjd) {
        this.namn = namn;
        this.höjd = höjd > 0 ? höjd : 0;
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
        StringBuilder text = new StringBuilder();
        text.append(getTypNamn()).append(" ").append(namn).append(", ");

        if (höjd < 0.5) {
            text.append((int) (höjd * 1000)).append(" cm hög");
        } else {
            text.append(String.format("%.1f", höjd)).append(" meter hög");
        }

        return text.toString();
    }
}
