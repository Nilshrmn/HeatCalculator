package ch.iet_gibb.heatcalculatorfx.model;

import ch.iet_gibb.heatcalculatorfx.property.Property;
import java.util.List;

/**
 * Das TankInterface definiert die grundlegenden Eigenschaften und Methoden,
 * die alle Tanktypen implementieren müssen. Es stellt sicher, dass jede
 * Tankklasse eine einheitliche Schnittstelle bietet, um die
 * Funktionalität und Interoperabilität zwischen verschiedenen Tanktypen zu gewährleisten.
 *
 * <p>
 * Implementierungen dieses Interfaces könnten verschiedene Tankarten wie
 * zylindrische, quadratische oder andere spezielle Tanks umfassen.
 * </p>
 *
 * @author Nils Herrmann
 * @version 1.0.0
 * @since 30.08.2024
 */
public interface TankInterface {

    /**
     * Gibt den Namen des Tanks zurück.
     *
     * @return Der Name des Tanks als {@code String}.
     */
    String getName();

    /**
     * Berechnet das Volumen des Tanks.
     *
     * @return Das Volumen des Tanks in Litern.
     */
    double berechneVolumen();

    /**
     * Gibt die Eigenschaften des Tanks als Liste von {@link Property}-Objekten zurück.
     *
     * @return Eine Liste von {@link Property}-Objekten, die die Eigenschaften des Tanks darstellen.
     */
    List<Property> getProperties();
}
