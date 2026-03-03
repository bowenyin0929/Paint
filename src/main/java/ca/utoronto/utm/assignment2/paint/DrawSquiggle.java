package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.ArrayList;

public class DrawSquiggle implements DrawingStrategy {
    private PaintModel model;
    private Squiggle previewsquiggle;

    public DrawSquiggle(PaintModel model) {
        this.model = model;
    }

    @Override
    public void onMousePressed(MouseEvent e) {
        previewsquiggle = new Squiggle(this.model.getBrushSize(), this.model.getCurrentColor());
        previewsquiggle.addpoint(new Point(e.getX(), e.getY()));
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewsquiggle != null) {
            previewsquiggle.addpoint(new Point(e.getX(), e.getY()));
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewsquiggle != null) {
            Squiggle completed_squiggle = previewsquiggle;
            model.addShape(completed_squiggle);
            previewsquiggle = null;
            return completed_squiggle;
        }
        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewsquiggle != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.RED);
            previewsquiggle.draw(g);

        }
    }
}
