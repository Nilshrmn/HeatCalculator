package ch.iet_gibb.heatcalculatorfx.view;

import ch.iet_gibb.heatcalculatorfx.controller.TankController;
import ch.iet_gibb.heatcalculatorfx.model.SuperTank;
import ch.iet_gibb.heatcalculatorfx.property.Property;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.Region;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

/**
 * Die TankView Klasse stellt die Ansicht für den aktuellen Tank dar.
 * Sie ist für das Anzeigen der Tankinformationen und das Navigieren durch Tanks verantwortlich.
 * <p>
 * Die Klasse verwendet JavaFX-Layout-Container und -Steuerelemente, um die
 * Informationen des Tanks visuell darzustellen.
 * </p>
 *
 * @author Nils Hermann
 * @version 1.0
 * @date 30.10.2024
 */
public class TankView {
    protected Stage stage;
    protected TankController controller;

    /**
     * Konstruktor zur Initialisierung der TankView mit dem Stage-Objekt und dem zugehörigen Controller.
     *
     * @param stage Der Haupt-Stage der JavaFX-Anwendung.
     * @param controller Der Controller, der die Steuerung der Ansicht übernimmt.
     */
    public TankView(Stage stage, TankController controller) {
        this.stage = stage;
        this.controller = controller;
    }

    /**
     * Startet die Ansicht mit den Daten des übergebenen Tanks.
     *
     * @param tank Der anzuzeigende Tank.
     */
    public void startView(SuperTank tank) {
        VBox layout = new VBox();
        layout.setPadding(new Insets(15, 15, 15, 15));
        layout.setSpacing(20);

        Text labelText = new Text();
        labelText.setText(tank.getTitle());
        labelText.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, 20));
        labelText.setStyle("-fx-font-family: monospace;-fx-fill: linear-gradient(from 0% 0% to 100% 200%, repeat, #dafdc0 0%, #a3a8e8 50%);");
        layout.getChildren().add(labelText);

        TilePane propertiesPane = new TilePane();
        propertiesPane.setPrefColumns(2);
        propertiesPane.setMaxWidth(Region.USE_PREF_SIZE);

        for (Property property : tank.getProperties()) {
            addPropertyToPane(property, propertiesPane);
        }

        layout.getChildren().add(propertiesPane);

        Button btnNext = new Button("→");
        btnNext.setOnAction(controller);
        layout.getChildren().add(btnNext);

        Scene scene = new Scene(layout, 600, 600);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Fügt ein Eigenschafts-Paar (Key und Value) zum Layout hinzu.
     *
     * @param property Die anzuzeigende Eigenschaft.
     * @param layout Das Pane, zu dem die Eigenschaft hinzugefügt wird.
     */
    protected void addPropertyToPane(Property property, Pane layout) {
        Font propertiesFont = Font.font("Tahoma", FontWeight.BOLD, 16);

        Text keyText = new Text(property.getKey());
        keyText.setFont(propertiesFont);
        keyText.setWrappingWidth(200);
        keyText.setTextAlignment(TextAlignment.LEFT);
        layout.getChildren().add(keyText);

        Text valueText = new Text(property.getValue());
        valueText.setFont(propertiesFont);
        valueText.setWrappingWidth(200);
        valueText.setTextAlignment(TextAlignment.RIGHT);
        layout.getChildren().add(valueText);
    }
}
