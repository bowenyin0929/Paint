package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import java.util.Observable;
import java.util.Observer;

public class PolylineTypePanel extends HBox implements Observer {
    private final View view;
    private final ComboBox<PolylineType> box;

    public PolylineTypePanel(View view) {
        this.view = view;
        setSpacing(10);
        setPadding(new Insets(10));
        this.box = new ComboBox<>();
        box.getItems().addAll(PolylineType.STRAIGHT, PolylineType.DASHED, PolylineType.DOTTED, PolylineType.ARROW);
        box.getSelectionModel().select(PolylineType.STRAIGHT);
        box.valueProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) view.getPaintModel().setPolylineType(newV);
        });
        view.getPaintModel().addObserver(this);

        getChildren().addAll(box);
    }

    @Override
    public void update(Observable o, Object arg) {

        boolean lock = view.getPaintModel().isPolylineInProgress();
        box.setDisable(lock);


        PolylineType modelType = view.getPaintModel().getPolylineType();
        if (box.getValue() != modelType) {
            box.getSelectionModel().select(modelType);
        }
    }
}