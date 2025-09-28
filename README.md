# BezierCurvesLab
Este proyecto es una implementación en **Java** de una herramienta interactiva para **visualizar y manipular curvas de Bézier**, desarrollado como parte de un laboratorio de cálculo y programación orientada a objetos.

## Descripción

La aplicación permite crear curvas de Bézier de diferentes órdenes (lineales, cuadráticas y cúbicas), manipular los puntos de control y observar cómo varía la forma de la curva.  
Es útil para estudiantes de cálculo, geometría y diseño asistido por computadora.  

La aplicación utiliza **JavaFX** para la interfaz gráfica y permite interactuar con las curvas en tiempo real.

## Funcionalidades

### Gestión de curvas
- Crear curvas de Bézier de orden lineal, cuadrático o cúbico.
- Visualizar la curva en el panel principal.
- Manipular los **puntos de control** arrastrándolos con el mouse.
- Animar un punto sobre la curva usando un slider de parámetro `t` que va de 0 a 1.
- Actualización en tiempo real de la curva al mover los puntos de control.

### Animación y visualización
- Punto animado recorriendo la curva según el parámetro `t`.
- Visualización de los **puntos de control y sus conexiones**.
- Experimento con la **suavidad y continuidad** de la curva.

### Interactividad y aprendizaje
- Aprender cómo los puntos de control afectan la forma de la curva.
- Experimentar con diferentes configuraciones de puntos.
- Ver de manera gráfica conceptos de parametrización y curvas paramétricas.

## Validaciones implementadas
- No se permite agregar puntos fuera de la ventana de visualización.  
- Actualización inmediata de la curva al mover un punto.  
- Animación fluida del parámetro `t`.  
- Manejo de errores internos de coordenadas y actualizaciones de UI.

## Tecnologías utilizadas
- Lenguaje: **Java 17**  
- Interfaz gráfica: **JavaFX**  
- Programación orientada a objetos (POO)  
- Manejo de eventos y animaciones en JavaFX  

## Estructura del proyecto
- `application/` → Paquete principal de la aplicación.  
  - `controller/` → Controladores que gestionan la lógica de las curvas (`BezierController`).  
  - `model/` → Clases matemáticas (`CurveModel`, `PointModel`).  
  - `ui/` → Componentes gráficos y paneles (`AnimationPanel`, `MainPanel`).  
  - `ApplicationMain.java` → Clase principal que inicia la aplicación.  

## Ejecución
1. Clonar el repositorio:

```bash
git clone https://github.com/Oswaldo-Sierra/Proyecto-de-laboratorio.git
