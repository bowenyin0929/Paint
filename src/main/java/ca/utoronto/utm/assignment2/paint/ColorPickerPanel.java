package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

public class ColorPickerPanel extends HBox {
    private final View view;
    private final ColorPicker picker;

    public ColorPickerPanel(View view) {
        this.view = view;
        this.picker = new ColorPicker(Color.BLACK);
        this.setPadding(new Insets(10));
        this.setSpacing(10);

        // update model color on selection
        this.picker.valueProperty().addListener((obs, oldC, newC) ->
                view.getPaintModel().setCurrentColor(newC)
        );

        this.getChildren().add(picker);
    }
}