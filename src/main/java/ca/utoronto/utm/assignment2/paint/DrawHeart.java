package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawHeart implements DrawingStrategy {
    private PaintModel model;
    private Point start;
    private Heart previewHeart;

    public DrawHeart(PaintModel model) { this.model = model; }

    @Override
    public void onMousePressed(MouseEvent e) {
        start = new Point(e.getX(), e.getY());
        previewHeart = new Heart(start, 0, 0, this.model.getBrushSize(), model.getCurrentColor(), model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewHeart != null) {
            double width = e.getX() - start.x;
            double height = e.getY() - start.y;
            previewHeart.setWidth(width);
            previewHeart.setHeight(height);
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewHeart != null) {
            Heart completed_heart = new Heart(
                    start,
                    previewHeart.getWidth(),
                    previewHeart.getHeight(),
                    model.getBrushSize(),
                    model.getCurrentColor(),
                    model.isfilled()
            );
            model.addShape(completed_heart);
            previewHeart = null;
            start = null;
            return completed_heart;
        }
        return null;
    }
    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewHeart != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.HOTPINK);
            previewHeart.setFilled(false);
            g.setLineWidth(model.getBrushSize());
            previewHeart.draw(g);
            g.stroke();
        }
    }
}