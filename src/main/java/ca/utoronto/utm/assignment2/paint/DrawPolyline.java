package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class DrawPolyline implements DrawingStrategy {
    private PaintModel model;
    private Polyline previewpolyline;
    private Point mouselocation;
    private View view;

    public DrawPolyline(PaintModel model, View view) {
        this.model = model;
        this.view = view;

    }

    @Override
    public void onMousePressed(MouseEvent e) {
        if (e.isSecondaryButtonDown()) {
            // add the shape if it exists
            if (this.previewpolyline != null) {
                model.addShape(previewpolyline);
                Command command = new AddShapeCommand(this.model, this.previewpolyline);
                this.view.getUndoStack().push(command);
                this.view.getRedoStack().clear();
                this.previewpolyline = null;
            }
            model.setPolylineInProgress(false);
            return;
        }

        if (previewpolyline == null) {
            this.previewpolyline = new Polyline(this.model.getBrushSize(), this.model.getCurrentColor(), this.model.getPolylineType());
            model.setPolylineInProgress(true);
        }

        Point point = new Point(e.getX(), e.getY());
        previewpolyline.addpoint(point);
        this.model.changed();
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        return;
    }

    public void onMouseMoved(MouseEvent e) {
        this.mouselocation = new Point(e.getX(), e.getY());

        if (this.previewpolyline != null) {
            model.changed();
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewpolyline != null) {
            ArrayList<Point> points = previewpolyline.getpoints();
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.RED);
            previewpolyline.draw(g);

            // draw current line
            if (!points.isEmpty() && this.mouselocation != null) {
                Point lastpoint = points.getLast();
                g.setLineDashes(10, 10);
                g.strokeLine(lastpoint.x, lastpoint.y, this.mouselocation.x, this.mouselocation.y);
                g.setLineDashes(0);
            }
        }
    }
}

