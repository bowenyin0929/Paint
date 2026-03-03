package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawTriangle implements DrawingStrategy {
    private final PaintModel model;
    private Point Top_Vertex;
    private Triangle preview;

    public DrawTriangle(PaintModel model) { this.model = model; }

    @Override
    public void onMousePressed(MouseEvent e) {
        Top_Vertex = new Point(e.getX(), e.getY());
        // start with a degenerate triangle at the apex
        preview = new Triangle(Top_Vertex, Top_Vertex, Top_Vertex, this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
        model.notifyObservers();    // forces PaintPanel to call drawPreview
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (Top_Vertex == null) return;

        // Horizontal drag controls base width; vertical drag controls height.
        double halfBase = Math.abs(e.getX() - Top_Vertex.x);
        double h        = Math.abs(e.getY() - Top_Vertex.y);
        double baseY    = Top_Vertex.y + (e.getY() >= Top_Vertex.y ? h : -h);

        Point left  = new Point(Top_Vertex.x - halfBase, baseY);
        Point right = new Point(Top_Vertex.x + halfBase, baseY);

        preview.setTop(Top_Vertex);
        preview.setLeft(left);
        preview.setRight(right);
        model.changed();
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (Top_Vertex == null) return null;

        double halfBase = Math.abs(e.getX() - Top_Vertex.x);
        double h        = Math.abs(e.getY() - Top_Vertex.y);
        double baseY    = Top_Vertex.y + (e.getY() >= Top_Vertex.y ? h : -h);

        Triangle t = new Triangle(
                Top_Vertex,
                new Point(Top_Vertex.x - halfBase, baseY),
                new Point(Top_Vertex.x + halfBase, baseY),
                this.model.getBrushSize(),
                this.model.getCurrentColor(),
                model.isfilled()
        );
        model.addShape(t);
        Top_Vertex = null;
        preview = null;
        return t;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (preview == null) return;
        GraphicsContext g = panel.getGraphicsContext2D();
        g.setLineDashes(10, 10);
        g.setStroke(Color.MEDIUMVIOLETRED);
        g.setLineWidth(this.model.getBrushSize());

        Point A = preview.getTop(), B = preview.getLeft(), C = preview.getRight();
        g.strokeLine(B.x, B.y, C.x, C.y);
        g.strokeLine(A.x, A.y, B.x, B.y);
        g.strokeLine(A.x, A.y, C.x, C.y);

        g.setLineDashes(0);
    }
}
