package application;

import application.controller.BezierController;
import application.math.CoordinateSystem;
import application.ui.AnimationPanel;
import application.ui.CanvasView;
import application.ui.ControlPanel;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

	// Constantes
	private static final int CANVAS_WIDTH = 700;
	private static final int CANVAS_HEIGHT = 500;
	private static final double SCALE = 20.0; // píxeles por unidad

	@Override
	public void start(Stage primaryStage) {

		// 1. Inicializar lógica matemática
		CoordinateSystem cs = new CoordinateSystem(CANVAS_WIDTH, CANVAS_HEIGHT, SCALE);

		// 2. Inicializar componentes de UI (Paneles y Canvas)
		ControlPanel controlPanel = new ControlPanel(null); // Pasa null temporalmente
		// MathPanel mathPanel = new MathPanel();
		AnimationPanel animationPanel = new AnimationPanel(null); // Pasa null temporalmente
		CanvasView canvasView = new CanvasView(CANVAS_WIDTH, CANVAS_HEIGHT, cs);

		// 3. Inicializar el controlador (UNE TODO)
		BezierController controller = new BezierController(canvasView, controlPanel, cs);

		// 4. Conectar la UI al controlador (callbacks)
		controlPanel.setController(controller);
		animationPanel.setController(controller);

		// NOTA: Para que compile, tendrías que añadir un método
		// setController(BezierController) a ControlPanel y AnimationPanel,
		// o pasar el 'controller' directamente en el constructor, como se hizo arriba.

		// 5. Configurar la escena
		VBox root = new VBox(10);
		root.setPadding(new Insets(10));
		root.getChildren().addAll(controlPanel, animationPanel, canvasView.getCanvas());

		Scene scene = new Scene(root);
		primaryStage.setTitle("Curvas de Bézier - Plano Cartesiano Paramétrico");
		primaryStage.setScene(scene);
		primaryStage.setResizable(false);
		primaryStage.show();

		// 6. Dibujo inicial
		canvasView.draw();
	}

	public static void main(String[] args) {
		// La lógica de impresión se mantiene aquí, pero podría moverse a una clase
		// Logging.
		System.out.println("=== Curvas de Bézier en Plano Cartesiano ===");
		launch(args);
	}
}