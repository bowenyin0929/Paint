package ca.utoronto.utm.assignment2.paint;

public class AddShapeCommand implements Command{

    private final PaintModel model;
    private final Shape shape;

    public AddShapeCommand(PaintModel model, Shape shape) {
        this.model = model;
        this.shape = shape;
    }

    @Override
    public void execute() {
        model.addShape(shape);
    }

    @Override
    public void unexecute() {
        model.removeShape(shape);
    }
}
