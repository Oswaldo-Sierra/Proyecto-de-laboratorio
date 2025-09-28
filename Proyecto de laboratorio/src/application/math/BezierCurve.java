// application.math.BezierCurve.java

package application.math;

import javafx.geometry.Point2D;
import java.util.ArrayList;
import java.util.List;

public class BezierCurve { // Renombrada de ParametricBezierCurve
	private List<Point2D> controlPoints; // En coordenadas cartesianas
	private String curveEquation;

	public BezierCurve() {
		this.controlPoints = new ArrayList<>();
		updateEquation();
	}

	// --- Métodos de Control de Puntos ---
	public void addPoint(Point2D cartesianPoint) {
		controlPoints.add(cartesianPoint);
		updateEquation();
	}

	public void updatePoint(int index, Point2D newCartesianPoint) {
		if (index >= 0 && index < controlPoints.size()) {
			controlPoints.set(index, newCartesianPoint);
			updateEquation();
		}
	}

	public List<Point2D> getControlPoints() {
		return controlPoints;
	}

	public String getEquation() {
		return curveEquation;
	}

	// La lógica de findNearestPoint se mueve al Controller para manejar la
	// TOLERANCE de pantalla

	// --- Lógica de Ecuación Paramétrica ---

	private void updateEquation() {
		// Lógica de generación de la string de la ecuación
		int n = controlPoints.size() - 1;
		if (n < 0) {
			curveEquation = "P(t) = Añade puntos de control";
			return;
		}

		StringBuilder eq = new StringBuilder("P(t) = ");
		for (int i = 0; i <= n; i++) {
			if (i > 0)
				eq.append(" + ");
			Point2D p = controlPoints.get(i);
			eq.append(String.format("(%.1f,%.1f)·B%d,%d(t)", p.getX(), p.getY(), i, n));
		}
		curveEquation = eq.toString();
	}

	private double bernsteinBasis(int i, int n, double t) {
		if (n == 0)
			return 1.0;
		return binomialCoefficient(n, i) * Math.pow(t, i) * Math.pow(1 - t, n - i);
	}

	private long binomialCoefficient(int n, int k) {
		if (k > n - k)
			k = n - k;
		long result = 1;
		for (int i = 0; i < k; i++) {
			result = result * (n - i) / (i + 1);
		}
		return result;
	}

	private double parametricCoord(double t, boolean isX) {
		if (controlPoints.isEmpty())
			return 0;

		double coord = 0;
		int n = controlPoints.size() - 1;

		for (int i = 0; i <= n; i++) {
			double basis = bernsteinBasis(i, n, t);
			coord += (isX ? controlPoints.get(i).getX() : controlPoints.get(i).getY()) * basis;
		}
		return coord;
	}

	public Point2D evaluateAt(double t) {
		return new Point2D(parametricCoord(t, true), parametricCoord(t, false));
	}

	public List<Point2D> generateParametricCurve(int numSegments) {
		List<Point2D> points = new ArrayList<>();
		if (controlPoints.size() < 2)
			return points;

		for (int i = 0; i <= numSegments; i++) {
			double t = (double) i / numSegments;
			points.add(evaluateAt(t)); // Coordenadas cartesianas
		}
		return points;
	}

	public Point2D getVelocityAt(double t) {
		if (controlPoints.size() < 2)
			return new Point2D(0, 0);

		double vx = 0, vy = 0;
		int n = controlPoints.size() - 1;

		for (int i = 0; i < n; i++) {
			double basis = bernsteinBasis(i, n - 1, t);
			Point2D p1 = controlPoints.get(i + 1);
			Point2D p0 = controlPoints.get(i);

			vx += n * (p1.getX() - p0.getX()) * basis;
			vy += n * (p1.getY() - p0.getY()) * basis;
		}
		return new Point2D(vx, vy);
	}
}