package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineJoin;

public class Heart implements Shape {
    private Point start;
    private double width;
    private double height;
    private double brushSize;
    private Color color;
    private boolean filled;

    public Heart(Point start, double width, double height, double brushSize, Color color, boolean filled) {
        this.start = start;
        this.width = width;
        this.height = height;
        this.brushSize = brushSize;
        this.color = color;
        this.filled = filled;
    }
    public double getWidth() { return width; }

    public double getHeight() { return height; }

    public Point getStart() { return start; }
    public void setWidth(double width) { this.width = width; }

    public void setHeight(double height) { this.height = height; }
    public boolean isFilled() { return filled; }
    public void setFilled(boolean filled) { this.filled = filled; }


    @Override
    public void draw(GraphicsContext g) {
        g.setLineWidth(brushSize);
        g.setLineJoin(StrokeLineJoin.ROUND);

        double x = start.x;
        double y = start.y;

        double w = Math.abs(width);
        double h = Math.abs(height);
        double signX = Math.signum(width);
        double signY = Math.signum(height);

        g.save();
        g.translate(x, y);
        g.scale(signX, signY);

        double topCurveHeight = h * 0.3;
        // Drawing heart shape(s) using Bezier curves
        if (filled) {
            g.setFill(color);
            g.beginPath();
            g.moveTo(0, topCurveHeight);
            g.bezierCurveTo(0, 0, w / 2, 0, w / 2, topCurveHeight);
            g.bezierCurveTo(w / 2, h / 1.1, 0, h, 0, h);
            g.bezierCurveTo(0, h, -w / 2, h / 1.1, -w / 2, topCurveHeight);
            g.bezierCurveTo(-w / 2, 0, 0, 0, 0, topCurveHeight);
            g.closePath();
            g.fill();
        }
        g.beginPath();
        g.setStroke(Color.BLACK);
        g.moveTo(0, topCurveHeight);
        g.bezierCurveTo(0, 0, w / 2, 0, w / 2, topCurveHeight);
        g.bezierCurveTo(w / 2, h / 1.1, 0, h, 0, h);
        g.bezierCurveTo(0, h, -w / 2, h / 1.1, -w / 2, topCurveHeight);
        g.bezierCurveTo(-w / 2, 0, 0, 0, 0, topCurveHeight);
        g.closePath();
        g.stroke();
        g.restore();
    }
}
