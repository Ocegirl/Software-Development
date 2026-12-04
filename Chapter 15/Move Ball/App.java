import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class App extends Application{
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }

    @Override 
    public void start(Stage primaryStage){
        CirclePane circlePane = new CirclePane();
        Button btUp = new Button("Up");
        Button btDown = new Button("Down");
        Button btLeft = new Button("Left");
        Button btRight = new Button("Right");
        HBox hBox = new HBox(btUp, btDown, btLeft, btRight);
        hBox.setSpacing(10);
        hBox.setAlignment(Pos.CENTER);

        btUp.setOnAction(e -> {
            circlePane.setTranslateY(circlePane.getTranslateY() > 10 ? circlePane.getTranslateY() - 5: 10);
        });
        btDown.setOnAction(e -> {
            circlePane.setTranslateY(circlePane.getTranslateY() < circlePane.getHeight() ? circlePane.getTranslateY() + 5 : circlePane.getHeight());
        });
        btLeft.setOnAction(e -> {
            circlePane.setTranslateX(circlePane.getTranslateX() > 0 ? circlePane.getTranslateX() - 5: 0);
        });
        btRight.setOnAction(e -> {
            circlePane.setTranslateX(circlePane.getTranslateX() < circlePane.getWidth() ? circlePane.getTranslateX() + 5: circlePane.getWidth());
        });

        BorderPane borderPane = new BorderPane(circlePane);
        borderPane.setBottom(hBox);
        Scene scene = new Scene(borderPane, 400, 350);
        primaryStage.setTitle("Move Ball");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

class CirclePane extends Pane{
    private Circle circle = new Circle(50);

    public CirclePane(){
        getChildren().add(circle);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.WHITE);
    }
}