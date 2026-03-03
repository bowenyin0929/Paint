package ca.utoronto.utm.assignment2.scribble;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class ScribblePanel extends Canvas implements EventHandler<MouseEvent>{
    private double lastx;
    private double lasty;

    public ScribblePanel(){
        super(200,200);
        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);

    }
    @Override
    public void handle(MouseEvent mouseEvent) {
        GraphicsContext gc = this.getGraphicsContext2D();
        double x = mouseEvent.getX();
        double y = mouseEvent.getY();
        gc.setFill(Color.RED);

        // prevents tailing

        if (mouseEvent.getEventType() == MouseEvent.MOUSE_DRAGGED) {

            gc.fillRect(x,y,1,1);
        }
    }
}
