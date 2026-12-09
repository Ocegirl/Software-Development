import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.*;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application{
    TextField tf = new TextField();
    BorderPane pane = new BorderPane();
    int count;
    Media media = new Media("https://liveexample.pearsoncmg.com/common/audio/anthem/anthem0.mp3");
    MediaPlayer mediaPlayer = new MediaPlayer(media);
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }

    @Override 
    public void start(Stage primaryStage){
        
        pane.setCenter(tf);
        tf.setOnAction(e -> {startCountdown(tf.getText());});
       
        Scene scene = new Scene(pane);
        primaryStage.setTitle("Stopwatch");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void startCountdown(String seconds){
        count = Integer.parseInt(seconds);
        tf.setEditable(false);
        tf.setText(Integer.toString(count));
        
        EventHandler<ActionEvent> eventHandler = e -> {
            count -= 1;
            tf.setText(Integer.toString(count));
            if(count == 0){
            mediaPlayer.play();
            }
        };

        Timeline animation = new Timeline(new KeyFrame(Duration.millis(1000), eventHandler));
        animation.setCycleCount(count);
        animation.play();
        
        
    }
}
