import java.io.*;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application{
    private String[][] options = {
        {"body type 1", "body type 2"},
        {"male", "female", "non-binary"},
        {"head shape 1", "head shape 2", "head shape 3", "head shape 4"}
    };
    private ComboBox<String> cboBT = new ComboBox<>();
    private ComboBox<String> cboG = new ComboBox<>();
    private ComboBox<String> cboHS = new ComboBox<>();
    private Pane characterPane = new Pane();
    private String filename = "character.dat";
    public static void main(String[] args) throws Exception {
        Application.launch(args);
    }
    @Override 
    public void start(Stage primaryStage){
        ObservableList<String> bodyType = FXCollections.observableArrayList(options[0]);
        cboBT.getItems().addAll(bodyType);
        cboBT.setValue(options[0][0]);
        cboBT.setOnAction(e -> {
            drawCharacter();
        });
        ObservableList<String> gender = FXCollections.observableArrayList(options[1]);
        cboG.getItems().addAll(gender);
        cboG.setValue(options[1][0]);
        cboG.setOnAction(e -> {
            drawCharacter();
        });
        ObservableList<String> headShape = FXCollections.observableArrayList(options[2]);
        cboHS.getItems().addAll(headShape);
        cboHS.setValue(options[2][0]);
        cboHS.setOnAction(e -> {
            drawCharacter();
        });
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
        pane.setCenter(characterPane);
        drawCharacter();

        Button savebt = new Button("Save");
        savebt.setOnAction(e -> {
            save();
        });
        Button loadbt = new Button("Load");
        loadbt.setOnAction(e -> {
            load();
        });
        TextField tf = new TextField(filename);
        tf.setOnAction(e -> {
            filename = tf.getText();
        });
        Label tfLabel = new Label("Filename: ");
        HBox saveBox = new HBox(10, savebt, loadbt, tfLabel, tf);
        pane.setBottom(saveBox);

        Scene scene = new Scene(pane);
        primaryStage.setTitle("Character Creation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void drawCharacter(){
        characterPane.getChildren().clear();
        Rectangle body = new Rectangle(50, 50, 50, 100);
        body.setStroke(Color.BLACK);
        body.setFill(Color.WHITE);
        switch (cboBT.getValue()) {
            case "body type 1":
                body.setArcWidth(0);
                body.setArcHeight(0);
                break;
            case "body type 2":
                body.setArcWidth(10);
                body.setArcHeight(10);
                break;
            default:
                break;
        }
        switch (cboHS.getValue()) {
            case "head shape 1":
                Circle circle = new Circle(75, 50, 35);
                circle.setStroke(Color.BLACK);
                circle.setFill(Color.WHITE);
                characterPane.getChildren().addAll(body, circle);
                break;
            case "head shape 2":
                Ellipse ellipse = new Ellipse(75, 50, 35, 40);
                ellipse.setStroke(Color.BLACK);
                ellipse.setFill(Color.WHITE);
                characterPane.getChildren().addAll(body, ellipse);
                break;
            case "head shape 3":
                Rectangle square = new Rectangle(45, 20, 60, 60);
                square.setStroke(Color.BLACK);
                square.setFill(Color.WHITE);
                square.setArcHeight(10);
                square.setArcWidth(10);
                characterPane.getChildren().addAll(body, square);
                break;
            case "head shape 4":
                Rectangle rectangle = new Rectangle(45, 15, 60, 70);
                rectangle.setStroke(Color.BLACK);
                rectangle.setFill(Color.WHITE);
                rectangle.setArcHeight(10);
                rectangle.setArcWidth(10);
                characterPane.getChildren().addAll(body, rectangle);
                break;
            default:
                break;
        }
        Circle gCircle = new Circle(15, 15, 5);
        gCircle.setStroke(Color.BLACK);
        gCircle.setFill(Color.WHITE);
        switch (cboG.getValue()) {
            case "male":
                Line line = new Line(15, 15, 25, 5);
                Line line2 = new Line(25, 5, 20, 5);
                Line line3 = new Line(25, 5, 25, 10);
                characterPane.getChildren().addAll(line, line2, line3, gCircle);
                break;
            case "female":
                Line line4 = new Line(15, 15, 15, 30);
                Line line5 = new Line(10, 25, 20, 25);
                characterPane.getChildren().addAll(line4, line5, gCircle);
                break;
            case "non-binary":
                characterPane.getChildren().add(gCircle);
                break;
            default:
                break;
        }
    }

    public void save(){
        String[] selections = {
            cboBT.getValue(), cboG.getValue(), cboHS.getValue()
        };
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(filename))) {
            output.writeObject(selections);
        }
        catch (IOException e){

        }
    } 

    public void load(){
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(filename))) {
            String[] newSelections = (String[])(input.readObject());
            cboBT.setValue(newSelections[0]);
            cboG.setValue(newSelections[1]);
            cboHS.setValue(newSelections[2]);
        } 
        catch (EOFException e) {
            
        }
        catch (IOException e){

        }
        catch (ClassNotFoundException e){

        }
    }
}
