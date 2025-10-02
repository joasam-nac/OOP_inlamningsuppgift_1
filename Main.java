package inlupp1;

public class Main {
    public static void main(String[] args) {
        Hotell g = new Hotell("Greenest");
        g.checkaInVäxt(new Palm("Laura", 5));
        g.checkaInVäxt(new Kaktus("Igge", 0.02));
        g.checkaInVäxt(new KöttätandeVäxt("MeatLoaf", 0.7));
        g.checkaInVäxt(new Palm("Olof", 3));

        SwingHotel gui = new SwingHotel(g);
        gui.startGUI();
    }
}