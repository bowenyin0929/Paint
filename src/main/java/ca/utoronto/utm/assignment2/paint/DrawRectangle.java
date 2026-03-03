package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawRectangle implements DrawingStrategy {
    private PaintModel model;
    private Rectangle previewRect;
    private Point startPoint;

    public DrawRectangle(PaintModel model) {
        this.model = model;
    }

    @Override
    public void onMousePressed(MouseEvent e) {
        startPoint = new Point(e.getX(), e.getY());
        previewRect = new Rectangle(startPoint, 0, 0, this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewRect != null && startPoint != null) {
            double x1 = startPoint.x;
            double y1 = startPoint.y;
            double x2 = e.getX();
            double y2 = e.getY();

            double topLeftX = Math.min(x1, x2);
            double topLeftY = Math.min(y1, y2);
            double width = Math.abs(x2 - x1);
            double height = Math.abs(y2 - y1);

            previewRect.setTopLeft(new Point(topLeftX, topLeftY));
            previewRect.setWidth(width);
            previewRect.setHeight(height);
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewRect != null) {
            if (previewRect.getWidth() > 0.5 && previewRect.getHeight() > 0.5) {
                Rectangle completed_rect = previewRect;
                model.addShape(completed_rect);
                previewRect = null;
                startPoint = null;
                return completed_rect;
            }
        }
        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewRect != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.BLUE);
            g.setLineWidth(this.model.getBrushSize());
            g.strokeRect(previewRect.getTopLeft().x, previewRect.getTopLeft().y,
                    previewRect.getWidth(), previewRect.getHeight());
        }
    }
}
