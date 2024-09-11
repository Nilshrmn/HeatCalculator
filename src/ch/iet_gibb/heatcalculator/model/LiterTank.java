package ch.iet_gibb.heatcalculator.model;



/**
 * Repräsentiert einen Tank, dessen Fassungsvermögen in Litern angegeben ist.
 * Diese Klasse enthält Attribute zur Beschreibung des Tanks sowie Methoden zur Verwaltung seiner Eigenschaften.
 *
 * <p>Der Liter_Tank modelliert einen Behälter, der eine bestimmte Menge an Flüssigkeit in Litern aufnehmen kann.
 * Die gespeicherte Energie wird anhand des Volumens und der maximalen Temperatur berechnet.
 * Diese Energie kann über eine bestimmte Anzahl von Tagen verteilt werden, abhängig von der Energieabgabe pro Tag.</p>
 *
 * <h2>Berechnung:</h2>
 * <p>Die gespeicherte Energie wird mit folgender Formel berechnet:</p>
 * <pre>
 * gespeicherteEnergie = volumenLiter * 4.2 * maxTemperatur / 1_000
 * </pre>
 * <p>Hierbei ist 4.2 die spezifische Wärmekapazität von Wasser (kJ/kg°C), und die Division durch 1_000 erfolgt,
 * um das Ergebnis in Kilowattstunden (kWh) umzurechnen.</p>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public class LiterTank {

    protected String name;
    protected int volumenLiter;
    protected int maxTemperatur;
    protected int energie;

    public LiterTank(String name, int volumenLiter, int maxTemperatur, int energie) {
        this.name = name;
        try {
            setVolumenLiter(volumenLiter);
            setMaxTemperatur(maxTemperatur);
            setEnergie(energie);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVolumenLiter() {
        return volumenLiter;
    }

    public void setVolumenLiter(int volumenLiter) {
        try {
            this.volumenLiter = checkNull(volumenLiter);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler beim Fassungsvermögen: " + e.getMessage());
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
            System.out.println("Fehler bei der Energieabgabe: " + e.getMessage());
        }
    }

    private int checkNull(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Der Wert muss größer als 0 sein.");
        }
        return value;
    }

    private void checkmaxTemperatur(int maxTemperatur) {
        if (maxTemperatur <= 30) {
            throw new IllegalArgumentException("Die Temperatur muss über 30 Grad sein.");
        }
    }

    public double berechneGespeicherteEnergie() {
        return volumenLiter * maxTemperatur * 1.16;
    }

    public double berechneHeizTage() {
        return berechneGespeicherteEnergie() / energie;
    }

    @Override
    public String toString() {
        return String.format(
                "Liter-Tank:\n" +
                        "Name: %s\n" +
                        "Fassungsvermögen: %d Liter\n" +
                        "Maximale Temperatur: %d Grad Celsius\n" +
                        "Gespeicherte Energie: %.2f kWh\n" +
                        "Benötigte Energie pro Tag: %d kWh\n" +
                        "Tage, die geheizt werden können: %.2f Tage",
                name,
                volumenLiter,
                maxTemperatur,
                berechneGespeicherteEnergie(),
                energie,
                berechneHeizTage()
                );
}
}
