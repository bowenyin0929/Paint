package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.input.KeyCombination;
import java.util.ArrayDeque;

public class View implements EventHandler<ActionEvent> {

        private PaintModel paintModel;
        private PaintPanel paintPanel;
        private ShapeChooserPanel shapeChooserPanel;
        private SizeSlider sizePanel;
        private ColorPickerPanel colorPanel;
        private FillStylePanel fillStylePanel;
        private PolylineTypePanel polylineTypePanel;
        private ArrayDeque<Command> undoStack = new ArrayDeque<>();
        private ArrayDeque<Command> redoStack = new ArrayDeque<>();

        public View(PaintModel model, Stage stage) {
            this.paintModel = model;

            this.paintPanel = new PaintPanel(this.paintModel, this);
            this.shapeChooserPanel = new ShapeChooserPanel(this);
            this.sizePanel = new SizeSlider(this);
            this.colorPanel = new ColorPickerPanel(this);
            this.fillStylePanel = new FillStylePanel(this);
            this.polylineTypePanel = new PolylineTypePanel(this);

            HBox hBox = new HBox();
            hBox.setAlignment(Pos.CENTER_LEFT);
            BorderPane root = new BorderPane();
            hBox.getChildren().add(this.sizePanel);
            root.setTop(createMenuBar());
            root.setCenter(this.paintPanel);
            this.paintPanel.widthProperty().bind(root.widthProperty()
                    .subtract(this.shapeChooserPanel.widthProperty()));
            this.paintPanel.heightProperty().bind(root.heightProperty()
                    .subtract(100));
            root.setLeft(this.shapeChooserPanel);
            root.setBottom(hBox);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Paint");
            hBox.getChildren().add(this.colorPanel);
            hBox.getChildren().add(this.fillStylePanel);
            hBox.getChildren().add(this.polylineTypePanel);
            stage.show();
        }

        public PaintModel getPaintModel() {
                return this.paintModel;
        }

        // ugly way to do this?
        // public void setMode(String mode){
        //    this.paintPanel.setMode(mode);
        // }
        private MenuBar createMenuBar() {

                MenuBar menuBar = new MenuBar();
                Menu menu;
                MenuItem menuItem;

                // A menu for File

                menu = new Menu("File");

                menuItem = new MenuItem("New");
                menuItem.setOnAction(this);
                menuItem.setAccelerator(KeyCombination.keyCombination("Ctrl+N"));
                menu.getItems().add(menuItem);

                // menuItem = new MenuItem("Open");
                // menuItem.setOnAction(this);
                // menu.getItems().add(menuItem);

                // menuItem = new MenuItem("Save");
                // menuItem.setOnAction(this);
                // menu.getItems().add(menuItem);

                // menu.getItems().add(new SeparatorMenuItem());

                menuItem = new MenuItem("Exit");
                menuItem.setOnAction(this);
                menuItem.setAccelerator(KeyCombination.keyCombination("Ctrl+E"));
                menu.getItems().add(menuItem);

                menuBar.getMenus().add(menu);

                // Another menu for Edit

                menu = new Menu("Edit");

                // menuItem = new MenuItem("Cut");
                // menuItem.setOnAction(this);
                // menu.getItems().add(menuItem);

                // menuItem = new MenuItem("Copy");
                // menuItem.setOnAction(this);
                // menu.getItems().add(menuItem);

                // menuItem = new MenuItem("Paste");
                // menuItem.setOnAction(this);
                // menu.getItems().add(menuItem);

                // menu.getItems().add(new SeparatorMenuItem());
                menuItem = new MenuItem("Undo");
                menuItem.setOnAction(this);
                menuItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Z"));
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Redo");
                menuItem.setOnAction(this);
                menuItem.setAccelerator(KeyCombination.keyCombination("Ctrl+Y"));
                menu.getItems().add(menuItem);

                menuBar.getMenus().add(menu);

                return menuBar;
        }

        public void setDrawingStrategy(DrawingStrategy strategy) {
                this.paintPanel.setDrawingStrategy(strategy);
        }


        @Override
        public void handle(ActionEvent event) {
            String command = ((MenuItem) event.getSource()).getText();

            switch (command) {
                case "New" -> handleNew();
                case "Exit" -> handleExit();
                case "Redo" -> handleRedo();
                case "Undo" -> handleUndo();
                default -> System.out.println("Unimplemented command: " + command);
            }
        }

    private void handleNew() {
        paintModel.clear(); // removes all shapes from model
        System.out.println("New canvas created.");
    }

    private void handleExit() {
        System.out.println("Exiting application...");
        Platform.exit();
    }

    private void handleRedo() {

        if (!this.redoStack.isEmpty()) {

            Command command = this.redoStack.pop();
            command.execute();
            this.undoStack.push(command);
            System.out.println("Readded latest shape");
        }

    }

    private void handleUndo() {

        if (!this.undoStack.isEmpty()) {
            Command command = this.undoStack.pop();
            command.unexecute();
            this.redoStack.push(command);
            System.out.println("Removed latest shape");
        }
    }

    // Helper method for PaintPanel.handle()
    public ArrayDeque<Command> getUndoStack() {
        return this.undoStack;
    }

    // Helper method for PaintPanel.handle()
    public ArrayDeque<Command> getRedoStack() {
        return this.redoStack;
    }

}
