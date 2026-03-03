package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawOval implements DrawingStrategy {
    private PaintModel model;
    private Oval previewOval;

    public DrawOval(PaintModel model) {
        this.model = model;
    }

    @Override
    public void onMousePressed(MouseEvent e) {
        Point start = new Point(e.getX(), e.getY());
        previewOval = new Oval(start, 0, 0, this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewOval != null) {
            double x1 = previewOval.getstartPoint().x;
            double y1 = previewOval.getstartPoint().y;
            double x2 = e.getX();
            double y2 = e.getY();

            previewOval.setEndPoint(new Point(e.getX(),e.getY()));

            double width = Math.abs(x2 - x1);
            double height = Math.abs(y2 - y1);

            previewOval.setWidth(width);
            previewOval.setHeight(height);
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewOval != null) {
            Oval completed_oval = previewOval;
            model.addShape(completed_oval);
            previewOval = null;
            return completed_oval;
        }
        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewOval != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.ORANGE);
            g.setLineWidth(this.model.getBrushSize());
            g.setLineDashes(10, 10);
            g.strokeOval(previewOval.getTopLeft().x, previewOval.getTopLeft().y,
                    previewOval.getWidth(), previewOval.getHeight());
            g.setLineDashes(0);
        }
    }
}
