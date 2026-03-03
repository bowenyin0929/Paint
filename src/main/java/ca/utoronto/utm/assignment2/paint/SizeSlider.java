package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;

public class SizeSlider extends HBox {

    private Slider slider;
    private View view;

    public SizeSlider(View view) {
        this.view = view;
        this.slider = new Slider(1, 10, 5);

        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);
        slider.setMajorTickUnit(1);
        slider.setSnapToTicks(true);

        this.setPadding(new Insets(10));
        this.setSpacing(10);

        this.slider.valueProperty().addListener((observable, oldvalue, newvalue) -> {
            view.getPaintModel().setBrushSize(newvalue.doubleValue());
        });

        this.getChildren().add(slider);
    }
}
