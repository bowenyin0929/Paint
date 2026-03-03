package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawCircle implements DrawingStrategy {
    private PaintModel model;
    private Point centre;
    private Circle previewCircle;

    public DrawCircle(PaintModel model) {
        this.model = model;
    }

    @Override
    public void onMousePressed(MouseEvent e) {
        centre = new Point(e.getX(), e.getY());
        previewCircle = new Circle(centre, 0, this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewCircle != null) {
            double dx = e.getX() - centre.x;
            double dy = e.getY() - centre.y;
            previewCircle.setRadius(Math.hypot(dx, dy));
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewCircle != null && previewCircle.getRadius() > 1) {
            Circle completed_circle = new Circle(centre, previewCircle.getRadius(),  this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
            model.addShape(completed_circle);
            previewCircle = null;
            centre = null;
            return completed_circle;
        }

        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewCircle != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.DARKORANGE);
            g.setLineWidth(this.model.getBrushSize());
            g.setLineDashes(10, 10);
            double r = previewCircle.getRadius();
            double x = centre.x - r;
            double y = centre.y - r;
            g.strokeOval(x, y, 2 * r, 2 * r);
            g.setLineDashes(0);
        }
    }
}
