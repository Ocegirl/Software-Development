import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }

    public void start(Stage primaryStage){
        ClockPane clock = new ClockPane((int)(Math.random()*100)%12, (int)((Math.random()*10)%2)*30 ,0);
        clock.setSecondHandVisible(false);
        Scene scene = new Scene(clock, 400, 400);
        primaryStage.setTitle("Clock");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
