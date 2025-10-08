package inlupp1;

public class Palm extends Växt {
    private static final Vätska VÄTSKE_TYP = Vätska.KRANVATTEN;
    private static final double VÄTSKE_BEHOV = 0.5;
    private static final String VÄXT_TYP = "Palmen";

    public Palm(String namn, double höjd) {
        super(namn, höjd);
    }

    @Override
    public String getTypNamn() {
        return VÄXT_TYP;
    }

    @Override
    public Vätska getVätska() {
        return VÄTSKE_TYP;
    }

    @Override
    public double vätskeBehov() {
        return super.getHöjd() * VÄTSKE_BEHOV;
    }
}
