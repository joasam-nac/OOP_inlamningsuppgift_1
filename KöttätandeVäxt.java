package inlupp1;

public class KöttätandeVäxt extends Växt {
    private static final Vätska VÄTSKE_TYP = Vätska.PROTEINDRYCK;
    private static final String VÄXT_TYP = "Köttätande växten";
    private static final double VÄTSKE_BAS_NIVÅ = 0.1;
    private static final double VÄTSKE_BEHOV = 0.2;

    public KöttätandeVäxt(String namn, double höjd) {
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
        return VÄTSKE_BAS_NIVÅ + (VÄTSKE_BEHOV * getHöjd());
    }
}
