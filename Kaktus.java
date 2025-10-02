package inlupp1;

public class Kaktus extends Växt{
    private static final Vätska VÄTSKE_TYP = Vätska.MINERALVATTEN;
    private static final String TYP_NAMN = "Kaktusen";
    private static double VÄTSKE_BEHOV = 0.02;

    public Kaktus(String namn, double höjd) {
        super(namn, höjd);
    }

    @Override
    public String getTypNamn() {
        return TYP_NAMN;
    }

    @Override
    public Vätska getVätska() {
        return VÄTSKE_TYP;
    }

    @Override
    public double vätskeBehov() {
        return VÄTSKE_BEHOV;
    }
}
