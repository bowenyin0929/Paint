package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

public interface DrawingStrategy {
    void onMousePressed(MouseEvent e);
    void onMouseDragged(MouseEvent e);
    Shape onMouseReleased(MouseEvent e);
    void drawPreview(PaintPanel panel);
    default void onMouseMoved(MouseEvent e) {};

}
