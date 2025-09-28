// application.ui.CanvasView.java

package application.ui;

import application.math.BezierCurve;
import application.math.CoordinateSystem;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import java.util.List;

public class CanvasView {

	private final Canvas canvas;
	private final GraphicsContext gc;
	private final CoordinateSystem cs;

	// Constantes de Dibujo (anteriormente en ParametricBezierTool)
	private static final double POINT_RADIUS = 6.0;

	// Estado del Dibujo
	private List<BezierCurve> curves;
	private BezierCurve selectedCurve;
	private int selectedPointIndex = -1;
	private boolean showAnimatedPoint = false;
	private double tValue = 0.0;

	public CanvasView(int width, int height, CoordinateSystem cs) {
		this.canvas = new Canvas(width, height);
		this.gc = canvas.getGraphicsContext2D();
		this.cs = cs;
	}

	public Canvas getCanvas() {
		return canvas;
	}

	// --- Métodos de Actualización de Estado ---
	public void setCurves(List<BezierCurve> curves) {
		this.curves = curves;
	}

	public void setSelectedPoint(BezierCurve curve, int index) {
		this.selectedCurve = curve;
		this.selectedPointIndex = index;
	}

	public void setShowAnimatedPoint(boolean show) {
		this.showAnimatedPoint = show;
	}

	public void setTValue(double t) {
		this.tValue = t;
	}

	// --- Métodos de Dibujo ---

	public void draw() {
		gc.clearRect(0, 0, cs.getCanvasWidth(), cs.getCanvasHeight());
		gc.setFill(Color.WHITE);
		gc.fillRect(0, 0, cs.getCanvasWidth(), cs.getCanvasHeight());

		drawCartesianPlane();

		if (curves != null) {
			for (BezierCurve curve : curves) {
				drawParametricCurve(curve);
			}
		}

		if (showAnimatedPoint && curves != null && !curves.isEmpty()) {
			drawAnimatedPoint(curves.get(0), tValue);
		}
	}


	private void drawCartesianPlane() {
	    gc.setFont(Font.font(10));
	    
	    // --- Lógica de la Cuadrícula (Grid) ---
	    gc.setStroke(Color.LIGHTGRAY);
	    gc.setLineWidth(0.5);

	    double maxX = cs.getMaxX();
	    double maxY = cs.getMaxY();
	    double originX = cs.getOriginX();
	    double originY = cs.getOriginY();
	    
	    // Líneas verticales (Grid)
	    for (double x = Math.floor(-maxX); x <= Math.ceil(maxX); x += 1) {
	        double screenX = cs.cartesianToScreenX(x);
	        if (screenX >= 0 && screenX <= cs.getCanvasWidth()) {
	            gc.strokeLine(screenX, 0, screenX, cs.getCanvasHeight());

	            // Etiquetas en X (solo si es un entero y, por ejemplo, divisible por 5 para no saturar)
	            if (x != 0 && Math.abs(x) % 5 == 0) {
	                gc.setFill(Color.GRAY);
	                gc.fillText(String.valueOf((int) x), screenX - 5, originY + 15);
	            }
	        }
	    }

	    // Líneas horizontales (Grid)
	    for (double y = Math.floor(-maxY); y <= Math.ceil(maxY); y += 1) {
	        double screenY = cs.cartesianToScreenY(y);
	        if (screenY >= 0 && screenY <= cs.getCanvasHeight()) {
	            gc.strokeLine(0, screenY, cs.getCanvasWidth(), screenY);

	            // Etiquetas en Y
	            if (y != 0 && Math.abs(y) % 5 == 0) {
	                gc.setFill(Color.GRAY);
	                gc.fillText(String.valueOf((int) y), originX + 5, screenY + 5);
	            }
	        }
	    }

	    // --- Lógica de los Ejes Principales (X y Y) ---
	    gc.setStroke(Color.BLACK);
	    gc.setLineWidth(2);

	    // Eje X
	    gc.strokeLine(0, originY, cs.getCanvasWidth(), originY);
	    // Eje Y
	    gc.strokeLine(originX, 0, originX, cs.getCanvasHeight());

	    // Etiquetas de ejes X, Y y Origen (0,0)
	    gc.setFill(Color.BLACK);
	    gc.setFont(Font.font(14));
	    gc.fillText("X", cs.getCanvasWidth() - 20, originY - 10);
	    gc.fillText("Y", originX + 10, 20);
	    gc.fillText("(0,0)", originX + 5, originY + 15);
	    
	    // Las flechas de los ejes también deben estar aquí, como en tu código original.
	}

	private void drawParametricCurve(BezierCurve curve) {
		// Lógica de drawParametricCurve() (Mover toda la lógica de dibujo de la curva
		// aquí)
		List<Point2D> controlPoints = curve.getControlPoints();
		if (controlPoints.isEmpty())
			return;

		// Dibujar polígono de control
		// ... (Usando cs.cartesianToScreen)

		if (controlPoints.size() > 1) {
	        gc.setStroke(Color.GRAY); // Color gris como en tu imagen
	        gc.setLineWidth(1);
	        
	        

	        for (int i = 0; i < controlPoints.size() - 1; i++) {
	            Point2D p1Screen = cs.cartesianToScreen(controlPoints.get(i).getX(), controlPoints.get(i).getY());
	            Point2D p2Screen = cs.cartesianToScreen(controlPoints.get(i + 1).getX(), controlPoints.get(i + 1).getY());
	            gc.strokeLine(p1Screen.getX(), p1Screen.getY(), p2Screen.getX(), p2Screen.getY());
	        }
	        
	        // ¡IMPORTANTE! Desactivar las líneas discontinuas antes de dibujar la curva principal
	        gc.setLineDashes(0); 
	    }
		
		// Dibujar curva paramétrica
		if (controlPoints.size() >= 2) {
			List<Point2D> curvePoints = curve.generateParametricCurve(100);
			gc.setStroke(Color.BLUE);
			gc.setLineWidth(3);
			for (int i = 0; i < curvePoints.size() - 1; i++) {
				Point2D p1Screen = cs.cartesianToScreen(curvePoints.get(i).getX(), curvePoints.get(i).getY());
				Point2D p2Screen = cs.cartesianToScreen(curvePoints.get(i + 1).getX(), curvePoints.get(i + 1).getY());
				gc.strokeLine(p1Screen.getX(), p1Screen.getY(), p2Screen.getX(), p2Screen.getY());
			}
		}

		// Dibujar puntos de control
		for (int i = 0; i < controlPoints.size(); i++) {
			Point2D cartPoint = controlPoints.get(i);
			Point2D screenPoint = cs.cartesianToScreen(cartPoint.getX(), cartPoint.getY());

			Color pointColor = (selectedCurve == curve && selectedPointIndex == i) ? Color.RED : Color.GREEN;

			// ... (Tu lógica de fillOval, strokeOval, y fillText)
			gc.setFill(pointColor);
			gc.fillOval(screenPoint.getX() - POINT_RADIUS, screenPoint.getY() - POINT_RADIUS, POINT_RADIUS * 2,
					POINT_RADIUS * 2);
			gc.setStroke(Color.BLACK);
			gc.setLineWidth(0.75); // <-- AJUSTE AQUÍ
			gc.strokeOval(screenPoint.getX() - POINT_RADIUS, screenPoint.getY() - POINT_RADIUS,
			             POINT_RADIUS * 2, POINT_RADIUS * 2);
			gc.setFill(Color.BLACK);
			gc.fillText(String.format("P%d(%.1f,%.1f)", i, cartPoint.getX(), cartPoint.getY()), screenPoint.getX() + 8,
					screenPoint.getY() - 8);
		}
	}

	private void drawAnimatedPoint(BezierCurve curve, double t) {
		// Lógica de drawAnimatedPoint()
		if (curve.getControlPoints().size() < 2)
			return;

		Point2D currentCartPoint = curve.evaluateAt(t);
		Point2D currentScreenPoint = cs.cartesianToScreen(currentCartPoint.getX(), currentCartPoint.getY());
		Point2D velocity = curve.getVelocityAt(t);

		// Dibujar punto actual (ORANGE)
		gc.setFill(Color.ORANGE);
		gc.fillOval(currentScreenPoint.getX() - 8, currentScreenPoint.getY() - 8, 16, 16);

		// Dibujar vector velocidad (RED)
		if (velocity.magnitude() > 0.1) {
			gc.setStroke(Color.RED);
			gc.setLineWidth(2);
			Point2D velocityEnd = cs.cartesianToScreen(currentCartPoint.getX() + velocity.getX() * 0.1,
					currentCartPoint.getY() + velocity.getY() * 0.1);
			gc.strokeLine(currentScreenPoint.getX(), currentScreenPoint.getY(), velocityEnd.getX(), velocityEnd.getY());
		}

		// Información del punto
		gc.setFill(Color.BLACK);
		gc.setFont(Font.font(12));
		gc.fillText(String.format("P(%.2f) = (%.2f, %.2f)", t, currentCartPoint.getX(), currentCartPoint.getY()),
				currentScreenPoint.getX() + 15, currentScreenPoint.getY() + 15);

		// Velocidad
		gc.setFill(Color.RED);
		gc.setFont(Font.font(10));
		gc.fillText(String.format("v(%.2f) = (%.2f, %.2f)", t, velocity.getX(), velocity.getY()),
				currentScreenPoint.getX() + 15, currentScreenPoint.getY() + 30);
	}
}