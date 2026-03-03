package ca.utoronto.utm.assignment2.paint;


import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import javafx.scene.paint.Color;
enum FillStyle {SOLID, OUTLINE}
enum PolylineType{STRAIGHT, DASHED, DOTTED, ARROW}

public class PaintModel extends Observable {

        // Unified list for all shapes — ensures correct draw order
        private final List<Shape> shapes = new ArrayList<>();
        private double brushSize = 5.0;
        private Color currentColor = Color.BLACK;
        private FillStyle fillStyle = FillStyle.SOLID;
        private PolylineType currentPolylineType = PolylineType.STRAIGHT;
        private boolean polylineInProgress = false;

        public PolylineType getPolylineType(){
            return currentPolylineType;
        }

        public void setPolylineType(PolylineType t){
            this.currentPolylineType = t;
            changed();
        }

        public boolean isPolylineInProgress(){
            return polylineInProgress;
        }

        public void setPolylineInProgress(boolean inProgress){
            this.polylineInProgress = inProgress;
            changed();
        }

        public FillStyle getFillStyle(FillStyle fillStyle) {
            return fillStyle;
        }

        public void setFillStyle(FillStyle fillStyle) {
            this.fillStyle = fillStyle;
            setChanged();
            notifyObservers(fillStyle);
        }

        public boolean isfilled(){
            return this.fillStyle == FillStyle.SOLID;
        }

    /**
         * Marks the model as changed and notifies all observers.
         */


        public void changed() {
                setChanged();
                notifyObservers();
        }

        public Color getCurrentColor() {
            return this.currentColor;
        }

        public void setCurrentColor(Color c) {
            this.currentColor = c;
            changed(); // <- your helper calls setChanged()+notifyObservers()
        }
    /**
         * Adds a shape to the model and notifies observers.
         * The most recently drawn shape will appear on top.
         */
        public void addShape(Shape shape) {
                shapes.add(shape);
                setChanged();
                notifyObservers(shape);
        }

    /**
     * Removes a shape to the model and notifies observers.
     */
        public void removeShape(Shape shape) {
                shapes.remove(shape);
                changed();
        }

        /**
         * Returns an unmodifiable view of the shape list.
         */
        public List<Shape> getShapes() {
                return shapes;
        }

        /**
         * Clears all shapes from the model.
         */
        public void clear() {
                shapes.clear();
                changed();
        }

        public void setBrushSize(double size) {
            this.brushSize = size;
            changed();
        }

        public double getBrushSize() {
            return this.brushSize;
        }


    /**
         * Draws all shapes in the correct order.
         * The first added shape is drawn first, so newer ones appear on top.
         */
        public void drawAll(GraphicsContext g) {
                for (Shape s : shapes) {

                        s.draw(g);
                }
        }
}
