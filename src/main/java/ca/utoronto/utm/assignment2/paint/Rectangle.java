package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle implements Shape {
    private Point topLeft;
    private double width;
    private double height;
    private double brushSize;
    private Color color;
    private boolean filled;

    public Rectangle(Point topLeft, double width, double height,  double size, Color color, boolean filled) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
        this.brushSize = size;
        this.color = color;
        this.filled = filled;
    }

    public Point getTopLeft() {
        return topLeft;
    }

    public void setTopLeft(Point topLeft) {
        this.topLeft = topLeft;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public boolean isFilled() { return filled; }

    @Override
    public void draw(GraphicsContext g) {
        double x = topLeft.x;
        double y = topLeft.y;
        double w = width;
        double h = height;

        g.setLineWidth(this.brushSize);
        if (filled) {
            g.setFill(color);
            g.fillRect(x, y, w, h);
        }

        // outline
        g.setStroke(Color.BLACK);
        g.strokeRect(x, y, w, h);
    }
}
