package ch.iet_gibb.heatcalculator.model;

/**
 * Repräsentiert einen quadratischen Tank für die Speicherung von Wasser.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung und Berechnung seiner Eigenschaften.
 *
 * <p>Ein quadratischer Tank speichert Wasser auf Basis seiner Höhe, Breite und Länge, und seine
 * gespeicherte Energie wird durch die Temperatur und das Volumen bestimmt.</p>
 *
 * <p>Beispiel für die Berechnung des Fassungsvermögens:</p>
 * <pre>
 * {@code
 * Quadratisch_Tank tank = new Quadratisch_Tank("QuadratischerTank1", 2000, 1000, 1000, 60, 10);
 * double volumen = tank.getFassungsvermoegen(); // Berechnet das Volumen in Litern
 * }
 * </pre>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class QuadratischTank {

    /** Der Name des Tanks. */
    protected String name;

    /** Die Höhe des Tanks in Millimetern. */
    protected int hoehe;

    /** Die Breite des Tanks in Millimetern. */
    protected int breite;

    /** Die Länge des Tanks in Millimetern. */
    protected int laenge;

    /** Die maximale Temperatur des gespeicherten Wassers im Tank in Grad Celsius. */
    protected int maxTemperatur;

    /** Die benötigte Energie pro Tag, um den Tank aufzuheizen, in kWh. */
    protected int energie;

    /**
     * Konstruktor zur Initialisierung eines quadratischen Tanks.
     *
     * @param name Der Name des Tanks.
     * @param hoehe Die Höhe des Tanks in Millimetern.
     * @param breite Die Breite des Tanks in Millimetern.
     * @param laenge Die Länge des Tanks in Millimetern.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     */
    public QuadratischTank(String name, int hoehe, int breite, int laenge, int maxTemperatur, int energie) {
        this.name = name;
        setHoehe(hoehe);
        setBreite(breite);
        setLaenge(laenge);
        setMaxTemperatur(maxTemperatur);
        setEnergie(energie);
    }

    /**
     * @return Der Name des Tanks.
     */
    public String getName() {
        return name;
    }

    /**
     * @param name Der Name des Tanks.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return Die Höhe des Tanks in Millimetern.
     */
    public int getHoehe() {
        return hoehe;
    }

    /**
     * Setzt die Höhe des Tanks, validiert den Wert und wirft eine Ausnahme bei ungültigem Wert.
     *
     * @param hoehe Die Höhe des Tanks in Millimetern.
     */
    public void setHoehe(int hoehe) {
        try {
            this.hoehe = checkNull(hoehe);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Höhe: " + e.getMessage());
        }
    }

    /**
     * @return Die Breite des Tanks in Millimetern.
     */
    public int getBreite() {
        return breite;
    }

    /**
     * Setzt die Breite des Tanks, validiert den Wert und wirft eine Ausnahme bei ungültigem Wert.
     *
     * @param breite Die Breite des Tanks in Millimetern.
     */
    public void setBreite(int breite) {
        try {
            this.breite = checkNull(breite);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Breite: " + e.getMessage());
        }
    }

    /**
     * @return Die Länge des Tanks in Millimetern.
     */
    public int getLaenge() {
        return laenge;
    }

    /**
     * Setzt die Länge des Tanks, validiert den Wert und wirft eine Ausnahme bei ungültigem Wert.
     *
     * @param laenge Die Länge des Tanks in Millimetern.
     */
    public void setLaenge(int laenge) {
        try {
            this.laenge = checkNull(laenge);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Länge: " + e.getMessage());
        }
    }

    /**
     * @return Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     */
    public int getMaxTemperatur() {
        return maxTemperatur;
    }

    /**
     * Setzt die maximale Temperatur des Wassers im Tank.
     * Validiert den Wert, sodass er über 30 Grad Celsius liegen muss.
     *
     * @param maxTemperatur Die maximale Temperatur in Grad Celsius.
     */
    public void setMaxTemperatur(int maxTemperatur) {
        try {
            checkmaxTemperatur(maxTemperatur);
            this.maxTemperatur = maxTemperatur;
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Maximaltemperatur: " + e.getMessage());
        }
    }

    /**
     * @return Die benötigte Energie pro Tag in kWh.
     */
    public int getEnergie() {
        return energie;
    }

    /**
     * Setzt die benötigte Energie für den Tank, validiert den Wert und wirft eine Ausnahme bei ungültigem Wert.
     *
     * @param energie Die benötigte Energie in kWh.
     */
    public void setEnergie(int energie) {
        try {
            this.energie = checkNull(energie);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei der Energie: " + e.getMessage());
        }
    }

    /**
     * Überprüft, ob die Maximaltemperatur über 30 Grad Celsius liegt.
     *
     * @param maxTemperatur Die maximale Temperatur.
     * @throws IllegalArgumentException Wenn die Temperatur kleiner oder gleich 30 Grad ist.
     */
    private void checkmaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
    }

    /**
     * Überprüft, ob ein gegebener Wert größer als 0 ist.
     *
     * @param value Der zu überprüfende Wert.
     * @return Der ursprüngliche Wert, wenn er gültig ist.
     * @throws IllegalArgumentException Wenn der Wert kleiner oder gleich 0 ist.
     */
    private int checkNull(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Der Wert muss größer als 0 sein.");
        }
        return value;
    }

    /**
     * Berechnet das Volumen des Tanks in Litern.
     *
     * @return Das Volumen des Tanks in Litern.
     */
    public double berechneVolumen() {
        return (hoehe * breite * laenge) / 1_000_000.0; // Volumen in Litern
    }

    /**
     * Berechnet die im Tank gespeicherte Energie basierend auf dem Volumen, der Temperaturdifferenz und dem Wasser.
     *
     * @return Die gespeicherte Energie in kWh.
     */
    public double berechneGespeicherteEnergie() {
        double volumen = berechneVolumen();
        return volumen * 4.18 * (maxTemperatur - 23) / 3600.0; // Energie in kWh
    }

    /**
     * Berechnet, wie viele Tage der Tank heizen kann, basierend auf der gespeicherten Energie und der benötigten Energie pro Tag.
     *
     * @return Die Anzahl der Tage, die der Tank heizen kann.
     */
    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    /**
     * Liefert eine textuelle Beschreibung des Tanks, einschließlich Name, Volumen, maximaler Temperatur, gespeicherter Energie und Heizdauer.
     *
     * @return Eine formatierte Zeichenkette mit den Informationen des Tanks.
     */
    @Override
    public String toString() {
        return String.format(
                "Quadratischer Tank:\n" +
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
                berechneHeizTage());
    }
}
