package ch.iet_gibb.heatcalculatorfx.model;

/**
 * Repräsentiert einen quadratischen Tank, der von der Superklasse Supertank erbt.
 * Diese Klasse erweitert die Superklasse um spezifische Eigenschaften eines quadratischen Tanks.
 *
 * <p>Der QuadratischTank ist eine spezielle Form eines Tanks, der die Höhe, Breite und Länge
 * als Dimensionen verwendet, um das Volumen zu berechnen und die damit verbundene
 * Energieverwaltung durchzuführen.</p>
 *
 * @see SuperTank
 *
 * @author Nils Hermann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class QuadratischTank extends SuperTank {

    /** Die Höhe des Tanks in Millimetern. */
    private int hoehe;

    /** Die Breite des Tanks in Millimetern. */
    private int breite;

    /** Die Länge des Tanks in Millimetern. */
    private int laenge;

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
        super(name, maxTemperatur, energie);
        setHoehe(hoehe);
        setBreite(breite);
        setLaenge(laenge);
    }

    /**
     * @return Die Höhe des Tanks in Millimetern.
     */
    public int getHoehe() {
        return hoehe;
    }

    /**
     * Setzt die Höhe des Tanks in Millimetern.
     *
     * @param hoehe Die Höhe des Tanks.
     * @throws IllegalArgumentException Wenn die Höhe kleiner oder gleich 0 ist.
     */
    public void setHoehe(int hoehe) {
        if (hoehe <= 0) {
            throw new IllegalArgumentException("Die Höhe muss größer als 0 sein.");
        }
        this.hoehe = hoehe;
    }

    /**
     * @return Die Breite des Tanks in Millimetern.
     */
    public int getBreite() {
        return breite;
    }

    /**
     * Setzt die Breite des Tanks in Millimetern.
     *
     * @param breite Die Breite des Tanks.
     * @throws IllegalArgumentException Wenn die Breite kleiner oder gleich 0 ist.
     */
    public void setBreite(int breite) {
        if (breite <= 0) {
            throw new IllegalArgumentException("Die Breite muss größer als 0 sein.");
        }
        this.breite = breite;
    }

    /**
     * @return Die Länge des Tanks in Millimetern.
     */
    public int getLaenge() {
        return laenge;
    }

    /**
     * Setzt die Länge des Tanks in Millimetern.
     *
     * @param laenge Die Länge des Tanks.
     * @throws IllegalArgumentException Wenn die Länge kleiner oder gleich 0 ist.
     */
    public void setLaenge(int laenge) {
        if (laenge <= 0) {
            throw new IllegalArgumentException("Die Länge muss größer als 0 sein.");
        }
        this.laenge = laenge;
    }

    /**
     * Berechnet das Volumen des quadratischen Tanks.
     *
     * @return Das Volumen des Tanks in Litern.
     */
    @Override
    public double berechneVolumen() {
        return (hoehe * breite * laenge) / 1_000_000.0; // Volumen in Litern
    }

    /**
     * Gibt eine textuelle Beschreibung des quadratischen Tanks zurück, einschließlich
     * Name, Volumen, maximaler Temperatur, gespeicherter Energie und Heizdauer.
     *
     * @return Eine formatierte Zeichenkette mit den Informationen des quadratischen Tanks.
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
                berechneHeizTage()
        );
    }
}
