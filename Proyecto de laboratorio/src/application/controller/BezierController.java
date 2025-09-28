// application.controller.BezierController.java

package application.controller;

import application.math.BezierCurve;
import application.math.CoordinateSystem;
import application.ui.AnimationPanel.AnimationPanelActions;
import application.ui.CanvasView;
import application.ui.ControlPanel.ControlPanelActions;
import application.ui.ControlPanel;
import javafx.geometry.Point2D;
import javafx.scene.input.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class BezierController implements ControlPanelActions, AnimationPanelActions {

	// Constantes
	private static final double TOLERANCE = 15.0; // Píxeles

	// Referencias a UI
	private final CanvasView canvasView;
	private final ControlPanel controlPanel;
	private final CoordinateSystem cs;

	// Estado del Modelo
	private final List<BezierCurve> curves;
	private BezierCurve currentCurve;

	// Estado del Controlador
	private EMode currentMode;
	private int selectedPointIndex;
	private BezierCurve selectedCurve;
	private boolean showAnimatedPoint;

	public BezierController(CanvasView canvasView, ControlPanel controlPanel, CoordinateSystem cs) {
		this.canvasView = canvasView;
		this.controlPanel = controlPanel;
		this.cs = cs;

		this.curves = new ArrayList<>();
		initializeApplicationState();
		setupCanvasHandlers();
	}

	private void initializeApplicationState() {
		currentMode = EMode.CREATE;
		selectedPointIndex = -1;
		selectedCurve = null;
		showAnimatedPoint = false;

		// Sincronizar UI
		setMode(EMode.CREATE);
		canvasView.setShowAnimatedPoint(showAnimatedPoint);

		createInitialCurve();
		canvasView.setCurves(curves);
	}

	// --- Lógica del Modelo ---

	private void createInitialCurve() {
		currentCurve = new BezierCurve();
		currentCurve.addPoint(new Point2D(-10, -8));
		currentCurve.addPoint(new Point2D(-5, 10));
		currentCurve.addPoint(new Point2D(5, 10));
		currentCurve.addPoint(new Point2D(10, -8));
		curves.add(currentCurve);
		updateEquationDisplay();
	}

	private void updateEquationDisplay() {
		String equation = (currentCurve != null && !currentCurve.getControlPoints().isEmpty())
				? currentCurve.getEquation()
				: "P(t) = Añade puntos de control";
		// mathPanel.updateEquation(equation);
	}

	// --- Implementación de ControlPanelActions ---

	@Override
	public void setMode(EMode mode) {
		currentMode = mode;
		String color = mode == EMode.CREATE ? "green" : (mode == EMode.EDIT ? "blue" : "red");
		controlPanel.updateMode(mode, color);

		// Resetear el estado de edición al cambiar de modo
		selectedCurve = null;
		selectedPointIndex = -1;
		canvasView.setSelectedPoint(null, -1);
		canvasView.draw();
	}

	@Override
	public void createNewCurve() {
		currentCurve = new BezierCurve();
		curves.add(currentCurve);
		setMode(EMode.CREATE);
		updateEquationDisplay();
	}

	@Override
	public void clearAll() {
		curves.clear();
		currentCurve = null;
		setMode(EMode.CREATE);
		updateEquationDisplay();
		canvasView.draw();
	}

	// --- Implementación de AnimationPanelActions ---

	@Override
	public void onSliderChange(double t) {
		canvasView.setTValue(t);
		if (currentMode == EMode.ANIMATE) {
			canvasView.draw();
		}
	}

	@Override
	public void toggleAnimatedPoint() {
		showAnimatedPoint = !showAnimatedPoint;
		canvasView.setShowAnimatedPoint(showAnimatedPoint);
		canvasView.draw();
	}

	// --- Handlers de Eventos de Canvas (Mouse) ---

	private void setupCanvasHandlers() {
		canvasView.getCanvas().setOnMousePressed(this::handleMousePressed);
		canvasView.getCanvas().setOnMouseDragged(this::handleMouseDragged);
		canvasView.getCanvas().setOnMouseReleased(this::handleMouseReleased);
		canvasView.getCanvas().setOnMouseMoved(this::handleMouseMoved);
		// ... (Tu lógica de teclado también va aquí, usando el método setMode)
	}

	private void handleMouseMoved(MouseEvent e) {
		Point2D cartesian = cs.screenToCartesian(e.getX(), e.getY());
		controlPanel.updateCoordinates(cartesian.getX(), cartesian.getY());
	}

	private void handleMousePressed(MouseEvent e) {
		Point2D screenPoint = new Point2D(e.getX(), e.getY());
		Point2D cartesianPoint = cs.screenToCartesian(e.getX(), e.getY());

		if (currentMode == EMode.CREATE) {
			if (currentCurve == null)
				createNewCurve();
			currentCurve.addPoint(cartesianPoint);
			updateEquationDisplay();
		} else if (currentMode == EMode.EDIT) {
			selectedCurve = null;
			selectedPointIndex = -1;

			// Buscar punto más cercano en todas las curvas
			for (BezierCurve curve : curves) {
				int index = findNearestPoint(curve, screenPoint);
				if (index != -1) {
					selectedCurve = curve;
					selectedPointIndex = index;
					break;
				}
			}
			canvasView.setSelectedPoint(selectedCurve, selectedPointIndex);
		}

		canvasView.draw();
	}

	private void handleMouseDragged(MouseEvent e) {
		if (currentMode == EMode.EDIT && selectedCurve != null && selectedPointIndex != -1) {
			Point2D newCartesianPoint = cs.screenToCartesian(e.getX(), e.getY());
			selectedCurve.updatePoint(selectedPointIndex, newCartesianPoint);
			updateEquationDisplay();
			canvasView.draw();
		}
	}

	private void handleMouseReleased(MouseEvent e) {
		// Deseleccionar al soltar
		selectedCurve = null;
		selectedPointIndex = -1;
		canvasView.setSelectedPoint(null, -1);
		canvasView.draw();
	}

	// Método auxiliar (movido del modelo a la capa de control)
	private int findNearestPoint(BezierCurve curve, Point2D screenPoint) {
		Point2D cartesianMouse = cs.screenToCartesian(screenPoint.getX(), screenPoint.getY());
		double toleranceCartesian = TOLERANCE / cs.getScale();

		for (int i = 0; i < curve.getControlPoints().size(); i++) {
			Point2D controlPoint = curve.getControlPoints().get(i);
			if (cartesianMouse.distance(controlPoint) <= toleranceCartesian) {
				return i;
			}
		}
		return -1;
	}

}