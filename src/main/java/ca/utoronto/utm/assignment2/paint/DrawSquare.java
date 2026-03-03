package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawSquare implements DrawingStrategy
{
    private PaintModel model;
    private Square previewSquare;
    public DrawSquare(PaintModel model){
        this.model = model;
    }


    @Override
    public void onMousePressed(MouseEvent e) {
        Point start = new Point(e.getX(), e.getY());
        previewSquare = new Square(start, 0, this.model.getBrushSize(), this.model.getCurrentColor(), model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewSquare != null) {
            double x1 = previewSquare.getstartPoint().x;
            double x2 = e.getX();

            previewSquare.setEndPoint(new Point(e.getX(),e.getY()));

            double length = Math.abs(x2 - x1);
            previewSquare.setLength(length);

        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {
        if (previewSquare != null) {
            Square completed_square = previewSquare;
            model.addShape(completed_square);
            previewSquare = null;
            return completed_square;
        }
        return null;
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewSquare != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.YELLOWGREEN);
            g.setLineWidth(this.model.getBrushSize());
            g.setLineDashes(5,5);
            g.strokeRect(previewSquare.getTopLeft().x, previewSquare.getTopLeft().y,
                    previewSquare.getLength(), previewSquare.getLength());
            g.setLineDashes(0);
        }
    }
}
