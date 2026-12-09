package app;

import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

import java.util.Random;

public class ShapesController {
    @FXML private Pane canvas;
    private double mouseX, mouseY;
    private Shape draggedShape;

    private final Random random = new Random();

    private Color getRandomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }

    @FXML
    private void addCircle() {
        double radius = 20 + random.nextDouble() * 50;
        javafx.scene.shape.Circle circle = new javafx.scene.shape.Circle(radius);
        circle.setFill(getRandomColor());

        circle.setLayoutX(random.nextDouble() * (canvas.getWidth() - radius * 2) + radius);
        circle.setLayoutY(random.nextDouble() * (canvas.getHeight() - radius * 2) + radius);

        circle.setUserData(new Circle(radius)); //связь с доменом
        canvas.getChildren().add(circle);
    }

    @FXML
    private void addRectangle() {
        double width = 40 + random.nextDouble() * 100;
        double height = 40 + random.nextDouble() * 100;
        javafx.scene.shape.Rectangle rect = new javafx.scene.shape.Rectangle(width, height);
        rect.setFill(getRandomColor());

        rect.setLayoutX(random.nextDouble() * (canvas.getWidth() - width));
        rect.setLayoutY(random.nextDouble() * (canvas.getHeight() - height));

        rect.setUserData(new Rectangle(width, height)); //связь с доменом
        canvas.getChildren().add(rect);
    }

    @FXML
    private void onCanvasPressed(MouseEvent event) {
        if (event.getButton() == MouseButton.PRIMARY) {
            draggedShape = null;
            for (int i = canvas.getChildren().size() - 1; i >= 0; i--) {
                Node node = canvas.getChildren().get(i);
                if (node instanceof Shape shape && shape.contains(event.getX() - shape.getLayoutX(), event.getY() - shape.getLayoutY())) {
                    draggedShape = shape;
                    mouseX = event.getX();
                    mouseY = event.getY();

                    //Поднятие на передний план
                    canvas.getChildren().remove(shape);
                    canvas.getChildren().add(shape);
                    break;
                }
            }
        } else if (event.getButton() == MouseButton.SECONDARY) {
            //Смена цвета правой кнопкой
            for (int i = canvas.getChildren().size() - 1; i >= 0; i--) {
                Node node = canvas.getChildren().get(i);
                if (node instanceof Shape shape && shape.contains(event.getX() - shape.getLayoutX(), event.getY() - shape.getLayoutY())) {
                    shape.setFill(getRandomColor());
                    break;
                }
            }
        }
    }

    @FXML
    private void onCanvasDragged(MouseEvent event) {
        if (draggedShape != null) {
            double deltaX = event.getX() - mouseX;
            double deltaY = event.getY() - mouseY;

            draggedShape.setLayoutX(draggedShape.getLayoutX() + deltaX);
            draggedShape.setLayoutY(draggedShape.getLayoutY() + deltaY);

            mouseX = event.getX();
            mouseY = event.getY();
        }
    }
}