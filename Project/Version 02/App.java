import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application{
    private String[][] options = {
        {"body type 1", "body type 2"},
        {"male", "female", "non-binary"},
        {"head shape 1", "head shape 2", "head shape 3", "head shape 4", "head shape 5"}
    };
    private String[] selected = {
        "body type 1", "male", "head shape 1"
    };
    private ComboBox<String> cboBT = new ComboBox<>();
    private ComboBox<String> cboG = new ComboBox<>();
    private ComboBox<String> cboHS = new ComboBox<>();
    private Pane characterPane = new Pane();
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }
    @Override 
    public void start(Stage primaryStage){
        ObservableList<String> bodyType = FXCollections.observableArrayList(options[0]);
        cboBT.getItems().addAll(bodyType);
        ObservableList<String> gender = FXCollections.observableArrayList(options[1]);
        cboG.getItems().addAll(gender);
        ObservableList<String> headShape = FXCollections.observableArrayList(options[2]);
        cboHS.getItems().addAll(headShape);
        Label labelBT = new Label("Body Type: ");
        Label labelG = new Label("Gender: ");
        Label labelHS = new Label("Head Shape: ");

        BorderPane pane = new BorderPane();
        BorderPane cboPane = new BorderPane();
        VBox cboLabelVBox = new VBox(20);
        VBox cboVBox = new VBox(10);
        cboVBox.getChildren().addAll(cboBT, cboG, cboHS);
        cboLabelVBox.getChildren().addAll(labelBT, labelG, labelHS);
        cboPane.setCenter(cboVBox);
        cboPane.setLeft(cboLabelVBox);
        pane.setLeft(cboPane);
        pane.setRight(characterPane);

        Scene scene = new Scene(pane);
        primaryStage.setTitle("Character Creation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public void drawCharacter(){
        
    }
}
