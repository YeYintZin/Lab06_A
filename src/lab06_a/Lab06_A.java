package lab06_a;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Lab06_A extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Lab06A");
        Pane root = new Pane();

        Rectangle rectangle1 = new Rectangle(10, 10, 500, 500);
        rectangle1.setStroke(Color.BLACK);
        rectangle1.setFill(null);
        root.getChildren().add(rectangle1);
        Rectangle rectangle2 = new Rectangle(60, 60, 400, 400);
        rectangle2.setStroke(Color.BLACK);
        rectangle2.setFill(null);
        root.getChildren().add(rectangle2);
        Rectangle rectangle3 = new Rectangle(110, 110, 300, 300);
        rectangle3.setStroke(Color.BLACK);
        rectangle3.setFill(null);
        root.getChildren().add(rectangle3);
        
        Line line1 = new Line(10, 10, 110, 110);
        root.getChildren().add(line1);
        Line line2 = new Line(0, 0, 0, 0);
        root.getChildren().add(line2);
        Line line3 = new Line(0, 0, 0, 0);
        root.getChildren().add(line3);
        Line line4 = new Line(0, 0, 0, 0);
        root.getChildren().add(line4);
        
        // Constants for the circle's geometry
        final int CENTER_X = 260, CENTER_Y = 260, RADIUS = 150;
        
        Circle circle = new Circle();
        circle.setCenterX(CENTER_X);
        circle.setCenterY(CENTER_Y);
        circle.setRadius(RADIUS);
        circle.setFill(Color.BLACK);
        root.getChildren().add(circle);
        
        Scene scene = new Scene(root, 520, 520);
        stage.setScene(scene);
        stage.show();
    }
    
}
