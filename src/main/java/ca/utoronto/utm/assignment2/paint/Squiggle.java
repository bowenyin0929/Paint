package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Squiggle implements Shape {

    private ArrayList<Point> points;
    private double brushSize;
    private Color color;

    public Squiggle(double size, Color color) {
        this.points = new ArrayList<Point>();
        this.brushSize = size;
        this.color = color;
    }

    public ArrayList<Point> getpoints() {
        return points;
    }

    public void addpoint(Point point) {
        this.points.add(point);
    }

    @Override
    public void draw(GraphicsContext g) {
        g.setStroke(this.color);
        g.setLineWidth(brushSize);
        for (int i = 1; i < points.size(); i++) {
            Point p1 = points.get(i-1);
            Point p2 = points.get(i);
            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }

}


