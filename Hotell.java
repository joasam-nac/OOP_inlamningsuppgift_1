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
        StringBuilder text = new StringBuilder(nyVäxt.getNamn());

        if (växter.contains(nyVäxt)) {
            text.append(" är redan incheckad på hotellet!");
        } else {
            växter.add(nyVäxt);
            text.append(" har checkat in.");
        }

        return text.toString();
    }

    public String checkaUtVäxt(String namn) {
        Växt v = hittaVäxt(namn);
        StringBuilder text = new StringBuilder(namn);

        if (v == null) {
            text.append(" finns inte hos hotellet!");
        } else {
            växter.remove(v);
            text.append(" har checkat ut.");
        }

        return text.toString();
    }

    public String hurVäxtSkaVattnas(String växtNamn) {
        Växt v = hittaVäxt(växtNamn);
        StringBuilder text = new StringBuilder(växtNamn);

        if (v == null) {
            text.append(" finns inte på hotellet!");
        } else {
            text.append(" behöver ")
                    .append(v.vätskeBehov())
                    .append(" Liter ")
                    .append(v.getVätska().toString());
        }

        return text.toString();
    }

    private Växt hittaVäxt(String namn) {
        for (Växt v : växter) if (namn.equalsIgnoreCase(v.getNamn())) return v;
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
        for (Växt v : växter) sb.append(" * ").append(v.toString()).append("\n");
        return sb.toString();
    }
}