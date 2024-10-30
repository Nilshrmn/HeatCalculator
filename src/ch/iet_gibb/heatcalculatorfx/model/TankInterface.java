package ch.iet_gibb.heatcalculatorfx.model;

import ch.iet_gibb.heatcalculatorfx.property.Property;
import java.util.List;

public interface TankInterface {
    String getName();

    double berechneVolumen();
    List<Property> getProperties();
}
