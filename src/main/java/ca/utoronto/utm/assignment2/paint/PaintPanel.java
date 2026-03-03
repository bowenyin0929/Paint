package ca.utoronto.utm.assignment2.paint;

import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private PaintModel model;
    private View view;
    private DrawingStrategy currentStrategy;

    public PaintPanel(PaintModel model, View view) {
        super();
        this.model = model;
        this.view = view;
        this.model.addObserver(this);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.setOnMouseMoved(event -> {
            if (this.currentStrategy != null) {
                this.currentStrategy.onMouseMoved(event);
            }
        });

        widthProperty().addListener((obs, oldVal, newVal) -> redraw());
        heightProperty().addListener((obs, oldVal, newVal) -> redraw());
    }

    public void setDrawingStrategy(DrawingStrategy strategy) {
        this.currentStrategy = strategy;
    }

    @Override
    public void handle(MouseEvent e) {
        if (currentStrategy == null) return;

        switch (e.getEventType().getName()) {
            case "MOUSE_PRESSED" -> currentStrategy.onMousePressed(e);
            case "MOUSE_DRAGGED" -> currentStrategy.onMouseDragged(e);
            case "MOUSE_RELEASED" -> {
                Shape shape = currentStrategy.onMouseReleased(e);
                if (shape != null) {
                    view.getUndoStack().push(new AddShapeCommand(this.model, shape));
                    view.getRedoStack().clear();
                }
            }
        }
        redraw();
    }



    private void redraw() {
        GraphicsContext g = this.getGraphicsContext2D();
        g.clearRect(0, 0, getWidth(), getHeight());

        // Delegate model drawing
        model.drawAll(g);

        // Draw preview from current strategy
        if (currentStrategy != null) {
            currentStrategy.drawPreview(this);
        }
    }

    @Override
    public void update(Observable o, Object arg) {
        redraw();
    }
}
