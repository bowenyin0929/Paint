package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;

import java.util.ArrayList;

public class Polyline implements Shape {

    private ArrayList<Point> points;
    private double brushSize;
    private Color color;
    private PolylineType type;

    public Polyline(double size, Color color, PolylineType type) {
        this.points = new ArrayList<Point>();
        this.brushSize = size;
        this.color = color;
        this.type = type;
    }


    public ArrayList<Point> getpoints() {
        return points;
    }

    public void addpoint(Point point) {
        this.points.add(point);
    }

    @Override
    public void draw(GraphicsContext g) {
        if (points.size() < 2) return;

        g.setLineWidth(brushSize);
        g.setStroke(color);
        g.setLineCap(StrokeLineCap.ROUND);
        double dash = 3 * brushSize;
        double gap  = 2 * brushSize;
        switch (type) {
            case STRAIGHT -> g.setLineDashes(0);
            case DASHED -> g.setLineDashes(dash, gap);
            case DOTTED -> g.setLineDashes(0, 2.5 * brushSize);
            case ARROW -> g.setLineDashes(0);
        }


        for (int i = 0; i < points.size() - 1; i++) {
            Point a = points.get(i);
            Point b = points.get(i + 1);
            g.strokeLine(a.x, a.y, b.x, b.y);
        }
        if (type == PolylineType.ARROW) {
            Point tail = points.get(points.size() - 2);
            Point tip  = points.get(points.size() - 1);
            drawArrowHead(g, tail, tip);
        }
        g.setLineDashes(0);
    }
    private void drawArrowHead(GraphicsContext g, Point tail, Point tip) {
        double dx = tip.x - tail.x;
        double dy = tip.y - tail.y;
        double theta = Math.atan2(dy, dx);
        double len = 6 * brushSize;
        double angle = Math.toRadians(25);
        double x1 = tip.x - len * Math.cos(theta - angle);
        double y1 = tip.y - len * Math.sin(theta - angle);
        double x2 = tip.x - len * Math.cos(theta + angle);
        double y2 = tip.y - len * Math.sin(theta + angle);

        g.strokeLine(tip.x, tip.y, x1, y1);
        g.strokeLine(tip.x, tip.y, x2, y2);
    }
}
