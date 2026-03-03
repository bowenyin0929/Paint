package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle implements Shape {
    private Point top, left, right;
    private double brushSize;
    private Color color;
    private boolean filled;

    public Triangle(Point top, Point left, Point right, double size, Color color, boolean filled) {
        this.top = top;
        this.left = left;
        this.right = right;
        this.brushSize = size;
        this.color = color;
        this.filled = filled;
    }

    public Point getTop(){
        return top;
    }
    public Point getLeft(){
        return left;
    }
    public Point getRight(){
        return right;
    }
    public void setTop(Point p){
        this.top = p;
    }
    public void setLeft(Point p){
        this.left = p;
    }
    public void setRight(Point p){
        this.right = p;
    }

    @Override
    public void draw(GraphicsContext g) {
        Point A = top, B = left, C = right;
        double[] xs = { A.x, B.x, C.x };
        double[] ys = { A.y, B.y, C.y };


        g.setLineWidth(this.brushSize);
        if (filled) {
            g.setFill(color);
            g.fillPolygon(xs, ys, 3);
        }

        // outline
        g.setStroke(Color.BLACK);
        g.strokePolygon(xs, ys, 3);
    }
}
