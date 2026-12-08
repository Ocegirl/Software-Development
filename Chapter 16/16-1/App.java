import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class App extends Application{
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }

    @Override 
    public void start(Stage primaryStage){
        BorderPane pane = new BorderPane();
        HBox buttonsLR = new HBox(20);
        Button btLeft = new Button("<=");
        Button btRight = new Button("=>");
        buttonsLR.getChildren().addAll(btLeft, btRight);
        buttonsLR.setAlignment(Pos.CENTER);
        pane.setBottom(buttonsLR);
        Text text = new Text(50, 50, "Programing is fun");
        Pane textPane = new Pane();
        textPane.getChildren().add(text);
        pane.setCenter(textPane);

        HBox buttonsColor = new HBox();
        RadioButton rbRed = new RadioButton("Red");
        RadioButton rbYellow = new RadioButton("Yellow");
        RadioButton rbBlack = new RadioButton("Black");
        RadioButton rbOrange = new RadioButton("Orange");
        RadioButton rbGreen = new RadioButton("Green");
        buttonsColor.getChildren().addAll(rbRed, rbYellow, rbBlack, rbOrange, rbGreen);
        buttonsColor.setAlignment(Pos.CENTER);
        pane.setTop(buttonsColor);
        ToggleGroup group = new ToggleGroup();
        rbRed.setToggleGroup(group);
        rbYellow.setToggleGroup(group);
        rbBlack.setToggleGroup(group);
        rbOrange.setToggleGroup(group);
        rbGreen.setToggleGroup(group);
        rbRed.setOnAction(e -> {
            if (rbRed.isSelected()){
                text.setFill(Color.RED);
            }
        });
        rbYellow.setOnAction(e -> {
            if (rbYellow.isSelected()){
                text.setFill(Color.YELLOW);
            }
        });
        rbBlack.setOnAction(e -> {
            if (rbBlack.isSelected()){
                text.setFill(Color.BLACK);
            }
        });
        rbOrange.setOnAction(e -> {
            if (rbOrange.isSelected()){
                text.setFill(Color.ORANGE);
            }
        });
        rbGreen.setOnAction(e -> {
            if (rbGreen.isSelected()){
                text.setFill(Color.GREEN);
            }
        });

        btLeft.setOnAction(e -> {text.setX(text.getX() - 10 > 0 ? text.getX() - 10: 0);});
        btRight.setOnAction(e -> {text.setX(text.getX() + 10 < pane.getWidth() - 100 ? text.getX() + 10: pane.getWidth() - 100);});
        
        Scene scene = new Scene(pane, 400, 200);
        primaryStage.setTitle("16-1");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
