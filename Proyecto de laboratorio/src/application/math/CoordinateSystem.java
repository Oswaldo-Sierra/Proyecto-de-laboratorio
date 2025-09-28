// application.math.CoordinateSystem.java

package application.math;

import javafx.geometry.Point2D;

public class CoordinateSystem {
	private final double scale;
	private final double originX;
	private final double originY;
	private final double canvasWidth;
	private final double canvasHeight;

	public CoordinateSystem(int canvasWidth, int canvasHeight, double scale) {
		this.canvasWidth = canvasWidth;
		this.canvasHeight = canvasHeight;
		this.scale = scale;
		this.originX = canvasWidth / 2.0;
		this.originY = canvasHeight / 2.0;
	}

	// --- Conversiones Screen -> Cartesian ---
	public double screenToCartesianX(double screenX) {
		return (screenX - originX) / scale;
	}

	public double screenToCartesianY(double screenY) {
		// Invertir Y para coordenadas matemáticas
		return -(screenY - originY) / scale;
	}

	public Point2D screenToCartesian(double screenX, double screenY) {
		return new Point2D(screenToCartesianX(screenX), screenToCartesianY(screenY));
	}

	// --- Conversiones Cartesian -> Screen ---
	public double cartesianToScreenX(double cartX) {
		return cartX * scale + originX;
	}

	public double cartesianToScreenY(double cartY) {
		// Invertir Y para coordenadas matemáticas
		return -cartY * scale + originY;
	}

	public Point2D cartesianToScreen(double cartX, double cartY) {
		return new Point2D(cartesianToScreenX(cartX), cartesianToScreenY(cartY));
	}

	// --- Getters para el dibujo del plano ---
	public double getOriginX() {
		return originX;
	}

	public double getOriginY() {
		return originY;
	}

	public double getScale() {
		return scale;
	}

	public double getMaxX() {
		return canvasWidth / (2 * scale);
	}

	public double getMaxY() {
		return canvasHeight / (2 * scale);
	}

	public double getCanvasWidth() {
		return canvasWidth;
	}

	public double getCanvasHeight() {
		return canvasHeight;
	}
}