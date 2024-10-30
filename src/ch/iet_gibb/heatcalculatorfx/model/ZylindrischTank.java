package ch.iet_gibb.heatcalculatorfx.model;

/**
 * Repräsentiert einen zylindrischen Tank, der von der Superklasse Supertank erbt.
 * Diese Klasse erweitert die Superklasse um spezifische Eigenschaften eines zylindrischen Tanks.
 */
public class ZylindrischTank extends SuperTank {

    /** Die Höhe des Tanks in Millimetern. */
    private int hoehe;

    /** Der Durchmesser des Tanks in Millimetern. */
    private int durchmesser;

    /**
     * Konstruktor zur Initialisierung eines zylindrischen Tanks.
     *
     * @param name Der Name des Tanks.
     * @param hoehe Die Höhe des Tanks in Millimetern.
     * @param durchmesser Der Durchmesser des Tanks in Millimetern.
     * @param maxTemperatur Die maximale Temperatur des Wassers im Tank in Grad Celsius.
     * @param energie Die benötigte Energie pro Tag, um den Tank zu heizen, in kWh.
     */
    public ZylindrischTank(String name, int hoehe, int durchmesser, int maxTemperatur, int energie) {
        super(name, maxTemperatur, energie);
        setHoehe(hoehe);
        setDurchmesser(durchmesser);
    }

    public int getHoehe() {
        return hoehe;
    }

    public void setHoehe(int hoehe) {
        if (hoehe <= 0) {
            throw new IllegalArgumentException("Die Höhe muss größer als 0 sein.");
        }
        this.hoehe = hoehe;
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public void setDurchmesser(int durchmesser) {
        if (durchmesser <= 0) {
            throw new IllegalArgumentException("Der Durchmesser muss größer als 0 sein.");
        }
        this.durchmesser = durchmesser;
    }

    @Override
    public double berechneVolumen() {
        return Math.PI * Math.pow(durchmesser / 2.0, 2) * hoehe / 1_000_000.0; // Volumen in Litern
    }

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
