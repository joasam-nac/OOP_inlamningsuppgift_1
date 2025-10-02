package inlupp1;

import java.util.ArrayList;
import java.util.List;

public class Hotell {
    private final String hotellNamn;
    private List<Växt> växter;

    public Hotell(String hotellNamn) {
        this.hotellNamn = hotellNamn;
        this.växter = new ArrayList<>();
    }

    public String checkaInVäxt(Växt nyVäxt) {
        if (växter.contains(nyVäxt)) {
            return nyVäxt.getNamn() + " är redan incheckad på hotellet!";
        }
        växter.add(nyVäxt);
        return nyVäxt.getNamn() + " har checkat in.";
    }

    public String checkaUtVäxt(String namn) {
        Växt v = hittaVäxt(namn);
        if (v == null) {
            return namn + " finns inte hos hotellet!";
        }
        växter.remove(v);
        return v.getNamn() + " har checkat ut.";
    }

    public String hurVäxtSkaVattnas(String växtNamn) {
        Växt v = hittaVäxt(växtNamn);
        if (v == null) return växtNamn + " finns inte på hotellet!";
        return v.getNamn() + " behöver " + v.vätskeBehov() + " Liter " + v.getVätska().toString();
    }

    private Växt hittaVäxt(String namn) {
        for (Växt v : växter) {
            if (namn.equalsIgnoreCase(v.getNamn())) return v;
        }
        return null;
    }

    public List<Växt> getVäxter() {
        return new ArrayList<>(växter);
    }

    public String getHotellNamn() {
        return hotellNamn;
    }

    @Override
    public String toString() {
        if (växter.isEmpty()) return "Inga växter är incheckade.";
        StringBuilder sb = new StringBuilder("Dessa växter bor på hotellet:\n\n");
        for (Växt v : växter) {
            sb.append(" * ").append(v.toString()).append("\n");
        }
        return sb.toString();
    }
}