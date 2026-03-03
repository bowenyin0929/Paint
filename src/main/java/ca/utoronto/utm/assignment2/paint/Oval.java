package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Oval implements Shape {
    private Point startPoint;
    private Point endPoint;
    private double width;
    private double height;
    private double brushSize;
    private Color color;
    private boolean filled;

    public Oval(Point start, double width, double height, double size, Color color, boolean filled) {
        this.startPoint = start;
        this.endPoint = start;
        this.width = width;
        this.height = height;
        this.brushSize = size;
        this.color = color;
        this.filled = filled;
    }

    public Point getstartPoint() {
        return startPoint;
    }

    public void setStartPoint(Point point) {
        this.startPoint = point;
    }

    public Point getendPoint() { return endPoint;}

    public void setEndPoint(Point point) {this.endPoint = point;}

    public Point getTopLeft() {
        double x = Math.min(startPoint.x, endPoint.x);
        double y = Math.min(startPoint.y, endPoint.y);
        return new Point(x, y);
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

    @Override
    public void draw(GraphicsContext g) {
        Point topLeft = getTopLeft();
        g.setLineWidth(this.brushSize);
        if (filled) {
            g.setFill(color);
            g.fillOval(topLeft.x, topLeft.y, width, height);
        }

        // outline
        g.setStroke(Color.BLACK);
        g.strokeOval(topLeft.x, topLeft.y, width, height);
    }
}
