package ch.iet_gibb.heatcalculator.model;



/**
 * Repräsentiert einen zylindrischen Tank für die Speicherung von Wasser.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung und Berechnung seiner Eigenschaften.
 *
 * <p>Ein zylindrischer Tank speichert Wasser auf Basis seiner Höhe und seines Durchmessers, und seine
 * gespeicherte Energie wird durch die Temperatur und das Volumen bestimmt.</p>
 *
 * <p>Beispiel für die Berechnung des Fassungsvermögens:</p>
 * <pre>
 * {@code
 * Zylindrisch_Tank tank = new Zylindrisch_Tank("ZylindrischerTank1", 2000, 1000, 60, 10);
 * double volumen = tank.getFassungsvermoegen(); // Berechnet das Volumen in Litern
 * }
 * </pre>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class ZylindrischTank {

    protected String name;
    protected int hoehe;
    protected int durchmesser;
    protected int maxTemperatur;
    protected int energie;

    // Konstruktor
    public ZylindrischTank(String name, int hoehe, int durchmesser, int maxTemperatur, int energie) {
        this.name = name;
        setHoehe(hoehe);
        setDurchmesser(durchmesser);
        setMaxTemperatur(maxTemperatur);
        setEnergie(energie);
    }

    // Getter und Setter

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHoehe() {
        return hoehe;
    }

    public void setHoehe(int hoehe) {
        try {
            this.hoehe = checkNull(hoehe);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Höhe: " + e.getMessage());
        }
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public void setDurchmesser(int durchmesser) {
        try {
            this.durchmesser = checkNull(durchmesser);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler beim Durchmesser: " + e.getMessage());
        }
    }

    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    public void setMaxTemperatur(int maxTemperatur) {
        try {
            checkmaxTemperatur(maxTemperatur);
            this.maxTemperatur = maxTemperatur;
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Maximaltemperatur: " + e.getMessage());
        }
    }

    public int getEnergie() {
        return energie;
    }

    public void setEnergie(int energie) {
        try {
            this.energie = checkNull(energie);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Energie: " + e.getMessage());
        }
    }

    // Hilfsmethoden

    private void checkmaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
    }

    private int checkNull(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Der Wert muss größer als 0 sein.");
        }
        return value;
    }

    // Berechnungsmethoden

    public double berechneVolumen() {
        return Math.PI * Math.pow(durchmesser / 2.0, 2) * hoehe / 1_000_000.0; // Volumen in Litern
    }

    public double berechneGespeicherteEnergie() {
        double volumen = berechneVolumen();
        return volumen * 4.18 * (maxTemperatur - 23) / 3600.0; // Energie in kWh
    }

    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    // toString-Methode

    @Override
    public String toString() {
        return String.format(
                "Zylindrischer Tank:\n" +
                        "Name: %s\n" +
                        "Fassungsvermögen: %.2f Liter\n" +
                        "Maximale Temperatur: %d Grad Celsius\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Benötigte Energie pro Tag: %d kWh\n" +
                        "Tage, die geheizt werden können: %.2f Tage",
                name,
                berechneVolumen(),
                maxTemperatur,
                berechneGespeicherteEnergie(),
                energie,
                berechneHeizTage()
                );
}
}
