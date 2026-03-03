package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class TextBox extends Rectangle {
    private String text;
    private Color textColor;

    public TextBox(Point topLeft, double width, double height, double brushSize, Color textColor, boolean filled) {
        super(topLeft, width, height, brushSize, Color.BLACK, filled);
        this.textColor = textColor != null ? textColor : Color.MAGENTA;
        this.text = "";
    }
    public void setText(String text) {
        this.text = text;
    }
    @Override
    public void draw(GraphicsContext g) {
       g.setFill(Color.WHITE);
       g.fillRect(getTopLeft().x, getTopLeft().y, getWidth(), getHeight());


        if (text != null && !text.isEmpty()) {
            g.setFill(textColor);

            double padding = 4;
            double availableWidth = getWidth() - 2 * padding;
            double availableHeight = getHeight() - 2 * padding;

            int fontSize = getFittingFontSize(text, availableWidth, availableHeight, g);
            g.setFont(new Font("Arial", fontSize));

            Text tempText = new Text(text);
            tempText.setFont(g.getFont());
            double textWidth = tempText.getLayoutBounds().getWidth();
            double textHeight = tempText.getLayoutBounds().getHeight();

            double startX = getTopLeft().x + (getWidth() - textWidth) / 2;
            double startY = getTopLeft().y + (getHeight() + textHeight) / 2;

            g.fillText(text, startX, startY);
        }

        g.setStroke(Color.BLACK);
        g.strokeRect(getTopLeft().x, getTopLeft().y, getWidth(), getHeight());
    }
    private int getFittingFontSize(String text, double boxWidth, double boxHeight, GraphicsContext g){
        int fontSize = 20;
        g.setFont(new Font("Arial", fontSize));
        Text tempText = new Text(text);
        tempText.setFont(g.getFont());

        double textWidth = tempText.getLayoutBounds().getWidth();
        double textHeight = tempText.getLayoutBounds().getHeight();

        while ((textWidth > boxWidth || textHeight > boxHeight) && fontSize > 6) {
            fontSize--;
            g.setFont(new Font("Arial", fontSize));
            tempText.setFont(g.getFont());
            textWidth = tempText.getLayoutBounds().getWidth();
            textHeight = tempText.getLayoutBounds().getHeight();
        }
        return fontSize;
    }
}