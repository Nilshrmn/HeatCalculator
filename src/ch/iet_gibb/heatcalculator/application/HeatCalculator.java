package ch.iet_gibb.heatcalculator.application;
import javafx.*;
import ch.iet_gibb.heatcalculator.model.QuadratischTank;
import ch.iet_gibb.heatcalculator.model.ZylindrischTank;
import ch.iet_gibb.heatcalculator.model.LiterTank;
/**
 * Die Klasse {@code HeatCalculator} dient als Einstiegspunkt in die Anwendung.
 * Sie erstellt verschiedene Tank-Objekte und zeigt ihre Details an.
 * Außerdem werden einige Getter-Methoden getestet, um zu zeigen, wie
 * auf die Eigenschaften der Tanks zugegriffen werden kann.
 * <p>
 * Die Tanks, die hier verwendet werden, sind:
 * <ul>
 *     <li>{@link QuadratischTank}</li>
 *     <li>{@link ZylindrischTank}</li>
 *     <li>{@link LiterTank}</li>
 * </ul>
 * </p>
 *
 * <h2>Ablauf:</h2>
 * <ol>
 *     <li>Erstellen der Objekte</li>
 *     <li>Ausgabe der Objekte</li>
 *     <li>Testen der Getter-Methoden</li>
 * </ol>
 *
 * @see QuadratischTank
 * @see ZylindrischTank
 * @see LiterTank
 *
 *
 *  @author Nils Herrmann
 *  @version 1.0.0
 *  @since 30.08.2024
 */
public class HeatCalculator {

    /**
     * Der Einstiegspunkt in die Anwendung.
     * Erstellt Instanzen von {@link QuadratischTank}, {@link ZylindrischTank}, und {@link LiterTank}.
     * Zeigt die Details der Tanks an und testet die Funktionalität der Getter-Methoden.
     *
     * @param args Kommandozeilenargumente (werden in dieser Anwendung nicht verwendet)
     */
    public static void main(String[] args) {
        // Erstellen der Objekte

        try {
            QuadratischTank Tank1 = new QuadratischTank("QuadratischerTank", 2000, 1000, 1000, 31, 10);
            System.out.println(Tank1);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Quadratischen Tanks, " + e.getMessage());
        }
        try {
            ZylindrischTank Tank2 = new ZylindrischTank("ZylindrischerTank1", 2000, 1000, 35, 10);
            System.out.println(Tank2);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Zylindrischen Tanks, " + e.getMessage());
        }
        try {
            LiterTank Tank3 = new LiterTank("LiterTank1", 5000, 31, 10);
            System.out.println(Tank3);
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Liter Tanks, " + e.getMessage());
        }
    }
    /**
     * Testet die Set- und Get-Methoden der Klassen Quadratisch_Tank, Zylindrisch_Tank und Liter_Tank.
     * Diese Methode kann separat aufgerufen werden, um sicherzustellen, dass die Getter und Setter korrekt funktionieren.
     */
    public static void testSetGetMethods() {
        System.out.println("\n\n--- Test der Set- und Get-Methoden ---");

        // Quadratisch_Tank testen
        try {
            QuadratischTank tank1 = new QuadratischTank("QuadratischerTankTest", 2000, 1000, 1000, 31, 10);
            tank1.setHoehe(2500);  // Teste die Set-Methoden
            tank1.setBreite(1200);
            System.out.println("Quadratisch Tank - Höhe: " + tank1.getHoehe());
            System.out.println("Quadratisch Tank - Breite: " + tank1.getBreite());
            System.out.println(tank1.toString());  // Teste toString()
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Quadratischen Tanks: " + e.getMessage());
        }

        // Zylindrisch_Tank testen
        try {
            ZylindrischTank tank2 = new ZylindrischTank("ZylindrischerTankTest", 2000, 1000, 35, 10);
            tank2.setHoehe(2200);  // Teste die Set-Methoden
            tank2.setDurchmesser(1100);
            System.out.println("Zylindrischer Tank - Höhe: " + tank2.getHoehe());
            System.out.println("Zylindrischer Tank - Durchmesser: " + tank2.getDurchmesser());
            System.out.println(tank2.toString());  // Teste toString()
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Zylindrischen Tanks: " + e.getMessage());
        }

        // Liter_Tank testen
        try {
            LiterTank tank3 = new LiterTank("LiterTankTest", 5000, 31, 10);
            tank3.setVolumenLiter(6000);  // Teste die Set-Methoden
            tank3.setMaxTemperatur(32);
            System.out.println("Liter Tank - Volumen: " + tank3.getVolumenLiter());
            System.out.println("Liter Tank - MaxTemp: " + tank3.getMaxTemperatur());
            System.out.println(tank3.toString());  // Teste toString()
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler bei Erstellung des Liter Tanks: " + e.getMessage());
 }
}
}