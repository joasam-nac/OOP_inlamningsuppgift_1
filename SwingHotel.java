package inlupp1;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class SwingHotel {
    private final Hotell hotell;
    private JFrame frame;
    private JTextArea textArea;

    public SwingHotel(Hotell hotell) {
        this.hotell = hotell;
    }

    public void startGUI() {
        Locale.setDefault(Locale.forLanguageTag("sv-SE"));

        frame = new JFrame("Hotell " + hotell.getHotellNamn());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setText(hotell.toString());
        JScrollPane scrollPane = new JScrollPane(textArea);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton showPlantsBtn = new JButton("Visa alla växter");
        JButton waterBtn = new JButton("Vattna växt");
        JButton checkInBtn = new JButton("Checka in växt");
        JButton checkOutBtn = new JButton("Checka ut växt");

        // alla knappar
        buttonPanel.add(showPlantsBtn);
        buttonPanel.add(waterBtn);
        buttonPanel.add(checkInBtn);
        buttonPanel.add(checkOutBtn);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // uppdatera textarean
        showPlantsBtn.addActionListener(_ -> updateText(hotell.toString()));

        waterBtn.addActionListener(_ -> {
            String name = JOptionPane.showInputDialog(frame, "Ange växtens namn att vattna:");
            if (name != null && !name.trim().isEmpty()) updateText(hotell.hurVäxtSkaVattnas(name));
        });

        checkInBtn.addActionListener(_ -> checkInDialog());

        // checka ut knapp
        checkOutBtn.addActionListener(_ -> {
            String name = JOptionPane.showInputDialog(frame, "Namn på växt att checka ut:");
            if (name != null && !name.trim().isEmpty()) updateText(hotell.checkaUtVäxt(name));
        });

        frame.setVisible(true);
    }

    private void updateText(String message) {
        textArea.setText("%s\n\n%s".formatted(message, hotell.toString()));
    }

    // fönster för att checka in växt
    private void checkInDialog() {
        String name = JOptionPane.showInputDialog(frame, "Namn på ny växt:");
        if (name == null || name.trim().isEmpty()) return;

        String[] types = {"Palm", "Kaktus", "Köttätande växt"};
        String choice = (String) JOptionPane.showInputDialog(
                frame,
                "Välj växttyp:",
                "Ny växt",
                JOptionPane.QUESTION_MESSAGE,
                null,
                types,
                types[0]
        );
        if (choice == null) return;

        String sizeInput = JOptionPane.showInputDialog(frame, "Ange höjd/längd i meter (t.ex. 1.5):");
        if (sizeInput == null || sizeInput.trim().isEmpty()) return;

        try {
            double size = Double.parseDouble(sizeInput);
            Växt nyVäxt = switch (choice) {
                case "Palm" -> new Palm(name, size);
                case "Kaktus" -> new Kaktus(name, size);
                case "Köttätande växt" -> new KöttätandeVäxt(name, size);
                default -> null;
            };

            if (nyVäxt != null) updateText(hotell.checkaInVäxt(nyVäxt));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Ogiltigt nummer för längd/höjd!");
        }
    }
}