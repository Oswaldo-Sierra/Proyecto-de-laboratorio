// application.ui.AnimationPanel.java
package application.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;

public class AnimationPanel extends HBox {

    private final Slider tSlider;
    private final Label parameterLabel;
    private final Button toggleAnimation;
    
    private AnimationPanelActions controller;

    public interface AnimationPanelActions {
        void onSliderChange(double t);
        void toggleAnimatedPoint();
    }

    public AnimationPanel(AnimationPanelActions controller) {
        super(10);
        this.controller = controller;

        // Estilo y padding
        this.setPadding(new Insets(5));
        this.setStyle("-fx-background-color: #e8e8e8; -fx-border-color: gray;");

        // Etiqueta del slider
        Label paramLabel = new Label("Parámetro t:");

        // Slider de t
        tSlider = new Slider(0, 1, 0);
        tSlider.setShowTickLabels(true);
        tSlider.setShowTickMarks(true);
        tSlider.setMajorTickUnit(0.25);
        tSlider.setMinorTickCount(4);
        tSlider.setPrefWidth(200);

        // Etiqueta que muestra el valor de t
        parameterLabel = new Label("t = 0.00");

        // Listener del slider (único)
        tSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            parameterLabel.setText(String.format("t = %.2f", newVal.doubleValue()));
            if (this.controller != null) {
                this.controller.onSliderChange(newVal.doubleValue());
            }
        });

        // Botón para mostrar el punto animado
        toggleAnimation = new Button("Mostrar P(t)");
        toggleAnimation.setOnAction(e -> {
            if (this.controller != null) {
                this.controller.toggleAnimatedPoint();
            }
        });

        // Agregar elementos al HBox
        this.getChildren().addAll(paramLabel, tSlider, parameterLabel, toggleAnimation);
    }

    // Obtener valor actual del slider
    public double getTValue() {
        return tSlider.getValue();
    }

    // Permite cambiar el controlador en tiempo de ejecución
    public void setController(AnimationPanelActions controller) {
        this.controller = controller;
    }
}
