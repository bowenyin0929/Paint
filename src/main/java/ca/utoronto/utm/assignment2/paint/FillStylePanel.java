package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;

public class FillStylePanel extends HBox {
    private final View view;

    public FillStylePanel(View view) {
        this.view = view;
        setSpacing(10);
        setPadding(new Insets(10));

        ToggleGroup g = new ToggleGroup();
        RadioButton solid   = new RadioButton("Solid");
        RadioButton outline = new RadioButton("Outline");
        solid.setToggleGroup(g);
        outline.setToggleGroup(g);
        solid.setSelected(true); // default

        g.selectedToggleProperty().addListener((obs, oldT, newT) -> {
            if (newT == solid) {
                view.getPaintModel().setFillStyle(FillStyle.SOLID);
            } else {
                view.getPaintModel().setFillStyle(FillStyle.OUTLINE);
            }
        });

        getChildren().addAll(solid, outline);
    }
}