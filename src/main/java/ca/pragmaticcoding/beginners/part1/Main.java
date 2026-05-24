package ca.pragmaticcoding.beginners.part1;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

//setup notes 1: gradle-9.5.0-bin; 'org.openjfx.javafxplugin' version '0.1.0'
//setup notes 2:
// java {
//    sourceCompatibility = '16'
//    targetCompatibility = '16'
//}
//setup notes 3: Settings > Build, Execution, Deployment > Build > Tools > Gradle JVM JAVA_HOME Oracle OpenJDK 25
//setup notes 4: Project Settings > Project > language level 16

public class Main extends Application {

    public static void main(String[] args) {

        launch(args);
    }

    private final StringProperty greeting = new SimpleStringProperty("");
    private final StringProperty name = new SimpleStringProperty("");

    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(createContent(), 400, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Region createContent() {
        VBox results = new VBox(20, createInputRow(), createOutputLabel(), createButton());
        results.setAlignment(Pos.CENTER);
        results.getStylesheets().add(String.valueOf(this.getClass().getResource(
                "/css/beginners.css").toExternalForm()));
        // C:\Users\barre\LearnJava\JavaFX1\src\main\resources\beginners.css
        return results;
    }

    private Node createButton() {
        Button results = new Button("Hello");
        results.setOnAction(event -> setGreeting());
        return results;
    }

    private Node createInputRow() {
        TextField textField = new TextField("");
        textField.textProperty().bindBidirectional(name);
        //Label namePrompt = new Label("Name: ");
        //namePrompt.getStyleClass().add("prompt-label");
        //HBox hBox = new HBox(6, new Label("Name:"), textField);
        HBox hBox = new HBox(6, styledLabel("Name:", "prompt-label"), textField);
        hBox.setAlignment(Pos.CENTER);
        return hBox;
    }

    private Node createOutputLabel() {
        Label results = styledLabel("", "greeting-label");
        //results.getStyleClass().add("greeting-label");
        results.textProperty().bind(greeting);
        return results;
    }

    private Label styledLabel(String contents, String classSelector) {
        Label results = new Label(contents);
        results.getStyleClass().add(classSelector);
        return results;
    }

    private void setGreeting() {
        greeting.set("Hello " + name.get());
    }
}
