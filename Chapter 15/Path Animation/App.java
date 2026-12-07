import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.util.Duration;



public class App extends Application{

	Pane pane = new Pane();
	PathTransition pt = new PathTransition();
	Rectangle rectangle = new Rectangle(0, 0, 25, 50);
	FadeTransition ft = new FadeTransition(Duration.millis(4000), rectangle);
	Polygon polygon = new Polygon(200, 25, 50, 25, 25, 125, 125, 225, 225, 125);
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }

    @Override 
    public void start(Stage primaryStage){

        rectangle.setFill(Color.ORANGE);
		polygon.setFill(Color.WHITE);
		polygon.setStroke(Color.BLACK);
        pane.getChildren().add(polygon);
        pane.getChildren().add(rectangle);

		
		pt.setDuration(Duration.millis(4000));
		pt.setPath(polygon);
		pt.setNode(rectangle);
		pt.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
		pt.setCycleCount(Timeline.INDEFINITE);
		pt.setAutoReverse(true);
		pt.play();

		
		ft.setFromValue(1.0);
		ft.setToValue(0.1);
		ft.setCycleCount(Timeline.INDEFINITE);
		ft.setAutoReverse(true);
		ft.play();

		polygon.setOnMousePressed(e -> pause());
		polygon.setOnMouseReleased(e -> play());
		
        
        Scene scene = new Scene(pane, 250, 250);
        primaryStage.setTitle("Path Animation");
        primaryStage.setScene(scene);
        primaryStage.show();
		
    }
	private void pause(){
		pt.pause();
		ft.pause();
	}
	private void play(){
		pt.play();
		ft.play();
	}
}
