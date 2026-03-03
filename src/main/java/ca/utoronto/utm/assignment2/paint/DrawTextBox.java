package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextInputDialog;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.Optional;

public class DrawTextBox implements DrawingStrategy {
    private PaintModel model;
    private TextBox previewBox;
    private Point startPoint;

    public DrawTextBox(PaintModel model) {
        this.model = model;
    }

    @Override
    public void onMousePressed(MouseEvent e) {
        startPoint = new Point(e.getX(), e.getY());
        previewBox = new TextBox(startPoint, 0, 0, model.getBrushSize(), model.getCurrentColor(),
                model.isfilled());
    }

    @Override
    public void onMouseDragged(MouseEvent e) {
        if (previewBox != null && startPoint != null) {
            double x1 = startPoint.x;
            double y1 = startPoint.y;
            double x2 = e.getX();
            double y2 = e.getY();

            double topLeftX = Math.min(x1, x2);
            double topLeftY = Math.min(y1, y2);
            double width = Math.abs(x2 - x1);
            double height = Math.abs(y2 - y1);

            previewBox.setTopLeft(new Point(topLeftX, topLeftY));
            previewBox.setWidth(width);
            previewBox.setHeight(height);
        }
    }

    @Override
    public Shape onMouseReleased(MouseEvent e) {

        final Shape[] shape_returner = new Shape[1];
        if (previewBox != null && previewBox.getWidth() > 0.5 && previewBox.getHeight() > 0.5) {
            TextInputDialog dialog = new TextInputDialog("");
            dialog.setHeaderText("Enter text:");
            dialog.setGraphic(null);

            int approxFontSize = 12;
            double padding = 4;
            int approxCharWidth = approxFontSize / 2;
            int maxCharsPerLine = (int) ((previewBox.getWidth() - 2*padding) / approxCharWidth);
            int maxLines = (int) ((previewBox.getHeight() - 2*padding) / approxFontSize);
            int maxTotalChars = maxCharsPerLine * maxLines;

            Optional<String> result = dialog.showAndWait();
            result.ifPresent(text -> {
                if (!text.isBlank()) {
                    if (text.length() > maxTotalChars) {
                        text = text.substring(0, maxTotalChars);
                    }
                    previewBox.setText(text);
                    TextBox completed_textbox = previewBox;
                    model.addShape(completed_textbox);
                    shape_returner[0] = completed_textbox;
                }
            });
        }
        previewBox = null;
        startPoint = null;
        return shape_returner[0];
    }

    @Override
    public void drawPreview(PaintPanel panel) {
        if (previewBox != null) {
            GraphicsContext g = panel.getGraphicsContext2D();
            g.setStroke(Color.BLACK);
            g.strokeRect(previewBox.getTopLeft().x, previewBox.getTopLeft().y,
                    previewBox.getWidth(), previewBox.getHeight());
        }
    }
}

