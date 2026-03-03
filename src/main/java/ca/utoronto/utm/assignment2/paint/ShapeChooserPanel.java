package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.control.ContentDisplay;
import javafx.scene.text.Text;

import java.util.ArrayList;

public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

        private View view;
        private ArrayList<Button> buttons = new ArrayList<>();
        private Button selectedButton = null;

        public ShapeChooserPanel(View view) {
                this.view = view;

                // All buttons to display (some shapes may not have strategies yet)
                String[] buttonLabels = { "Circle", "Oval", "Rectangle", "Square", "Squiggle", "Polyline","Triangle",
                                                "Heart", "TextBox"};

                int row = 0;
                for (String label : buttonLabels) {
                        Button button = new Button(label);

                        Text icon = new Text();
                        switch (label) {
                                case "Circle": icon.setText("O"); break;
                                case "Oval": icon.setText("0"); break;
                                case "Rectangle": icon.setText("▭"); break;
                                case "Square": icon.setText("□"); break;
                                case "Squiggle": icon.setText("~"); break;
                                case "Polyline": icon.setText("vv"); break;
                                case "Triangle": icon.setText("△"); break;
                                case "Heart": icon.setText("♥"); break;
                                case "TextBox":icon.setText("Text ▭");break;
                        }

                        button.setGraphic(icon);
                        button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                        button.setMinWidth(100);
                        this.add(button, 0, row++);
                        button.setOnAction(this);
                        buttons.add(button);
                }
        }

        @Override
        public void handle(ActionEvent event) {
                Button clickedButton = (Button) event.getSource();
                String shapeType = clickedButton.getText();

                // Assign the correct drawing strategy based on shape type
                switch (shapeType) {
                        case "Circle":
                                view.setDrawingStrategy(new DrawCircle(view.getPaintModel()));
                                break;
                        case "Oval":
                                view.setDrawingStrategy(new DrawOval(view.getPaintModel()));
                                break;
                        case "Rectangle":
                                view.setDrawingStrategy(new DrawRectangle(view.getPaintModel()));
                                break;
                        case "Squiggle":
                                view.setDrawingStrategy(new DrawSquiggle(view.getPaintModel()));
                                break;
                        case "Square":
                                view.setDrawingStrategy(new DrawSquare(view.getPaintModel()));
                                break;
                        case "Polyline":
                                view.setDrawingStrategy(new DrawPolyline(view.getPaintModel(), this.view));
                                break;
                        case "Triangle":
                                view.setDrawingStrategy(new DrawTriangle(view.getPaintModel()));
                                break;
                        case "Heart":
                                view.setDrawingStrategy(new DrawHeart(view.getPaintModel()));
                                break;
                        case "TextBox":
                                view.setDrawingStrategy(new DrawTextBox(view.getPaintModel()));
                                break;
                        default:
                                view.setDrawingStrategy(null);
                }

                // Reset all button styles
                for (Button b : buttons) {
                        b.setStyle("");
                }

                // Highlight the selected button
                clickedButton.setStyle("-fx-background-color: lightblue; -fx-font-weight: bold;");
                this.selectedButton = clickedButton;

                System.out.println("Selected drawing tool: " + shapeType);
        }
}
