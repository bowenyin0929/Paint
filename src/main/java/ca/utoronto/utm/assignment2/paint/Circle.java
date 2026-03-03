package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class Circle implements Shape {
        private Point centre;
        private double radius;
        private double brushSize;
        private Color color;
        private boolean filled;

        public Circle(Point centre, double radius, double size, Color color, boolean filled) {
                this.centre = centre;
                this.radius = radius;
                this.brushSize = size;
                this.color = color;
                this.filled = filled;
        }

        public Point getCentre() {
                return centre;
        }

        public void setCentre(Point centre) {
                this.centre = centre;
        }

        public double getRadius() {
                return radius;
        }

        public void setRadius(double radius) {
                this.radius = radius;
        }

        @Override
        public void draw(GraphicsContext g) {
                double topLeftX = centre.x - radius;
                double topLeftY = centre.y - radius;
                double diameter = 2 * radius;

                // fill
                g.setLineWidth(this.brushSize);
                if (filled) {
                    g.setFill(color);
                    g.fillOval(topLeftX, topLeftY, diameter, diameter);
                }

                // outline
                g.setStroke(Color.BLACK);
                g.strokeOval(topLeftX, topLeftY, diameter, diameter);

        }

}
