package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Square implements Shape {

    private Point startPoint;
    private Point endPoint;
    private double length;
    private double brushSize;
    private Color color;
    private boolean filled;

    public Square(Point start, double length, double size, Color color, boolean filled) {
        this.startPoint = start;
        this.endPoint = start;
        this.length = length;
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
        double topx;
        double topy;
        if (startPoint.x > endPoint.x) {
            topx = startPoint.x - length;
        }
        else {
            topx = startPoint.x;
        }
        if (startPoint.y > endPoint.y) {
            topy = startPoint.y - length;
        }
        else {
            topy = startPoint.y;
        }
        return new Point(topx, topy);
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    @Override
    public void draw(GraphicsContext g) {
        Point topLeft = getTopLeft();
        g.setLineWidth(this.brushSize);
        if (filled){
            g.setFill(this.color);
            g.fillRect(topLeft.x, topLeft.y, length, length);
        }

        // outline
        g.setStroke(Color.BLACK);
        g.strokeRect(topLeft.x, topLeft.y, length, length);
    }
}
