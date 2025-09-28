// application.ui.ControlPanel.java

package application.ui;

import application.controller.BezierController;
import application.controller.EMode;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class ControlPanel extends HBox {

    private final Label modeLabel;
    private final Label coordinatesLabel;

    public interface ControlPanelActions {
        void setMode(EMode mode);
        void createNewCurve();
        void clearAll();
    }

    public ControlPanel(ControlPanelActions controller) {
        super(10);
        this.setPadding(new Insets(5));

        Button createBtn = new Button("Crear (C)");
        createBtn.setOnAction(e -> controller.setMode(EMode.CREATE));

        Button editBtn = new Button("Editar (E)");
        editBtn.setOnAction(e -> controller.setMode(EMode.EDIT));

        Button animateBtn = new Button("Animar (A)");
        animateBtn.setOnAction(e -> controller.setMode(EMode.ANIMATE));

        Button newCurveBtn = new Button("Nueva Curva");
        newCurveBtn.setOnAction(e -> controller.createNewCurve());

        Button clearBtn = new Button("Limpiar");
        clearBtn.setOnAction(e -> controller.clearAll());

        modeLabel = new Label("Modo: CREATE");
        modeLabel.setStyle("-fx-font-weight: bold;");

        coordinatesLabel = new Label("Coordenadas: (0, 0)");
        coordinatesLabel.setStyle("-fx-text-fill: blue;");

        this.getChildren().addAll(createBtn, editBtn, animateBtn, newCurveBtn, clearBtn,
                modeLabel, coordinatesLabel);
    }

    public void updateMode(EMode mode, String color) {
        modeLabel.setText("Modo: " + mode.toString());
        modeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: " + color + ";");
    }

    public void updateCoordinates(double cartX, double cartY) {
        coordinatesLabel.setText(String.format("Coordenadas: (%.2f, %.2f)", cartX, cartY));
    }

	public void setController(BezierController controller) {
		// Re-asignar los handlers de eventos
	    this.getChildren().stream()
	        .filter(node -> node instanceof Button)
	        .forEach(node -> {
	            Button btn = (Button) node;
	            String text = btn.getText();
	            if (text.contains("Crear")) {
	                btn.setOnAction(e -> controller.setMode(EMode.CREATE));
	            } else if (text.contains("Editar")) {
	                btn.setOnAction(e -> controller.setMode(EMode.EDIT));
	            } else if (text.contains("Animar")) {
	                btn.setOnAction(e -> controller.setMode(EMode.ANIMATE));
	            } else if (text.contains("Nueva")) {
	                btn.setOnAction(e -> controller.createNewCurve());
	            } else if (text.contains("Limpiar")) {
	                btn.setOnAction(e -> controller.clearAll());
	            }
	        });
		
	}
}