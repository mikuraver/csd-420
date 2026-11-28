/*
 * Rebecca Palmer
 * CSD 420
 * Assignment 7.2
 * 11/28/26
 */

/*
 * This code is a JavaFX project that will create four circles and then style
 * them using a CSS file example from the textbook.
 */

package com.mycompany;

/* IMPORTS */
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Circles extends Application {
    
    /* JAVA FX METHOD */
    @Override
    public void start(Stage stage) {
        //Creates main container to fill with StackPanes.
        HBox root = new HBox(5);
        root.setPadding(new Insets(5));
        root.setAlignment(Pos.CENTER);
        
        //Creates four circles.
        Circle circ1 = new Circle(25);
        Circle circ2 = new Circle(25);
        Circle circ3 = new Circle(25);
        Circle circ4 = new Circle(25);
        
        //Applies styles from CSS file to the circles.
        circ1.getStyleClass().add("plaincircle");
        circ2.getStyleClass().add("plaincircle");
        circ3.setId("redcircle");
        circ4.setId("greencircle");
        
        //Creates bordered StackPane for each circle.
        StackPane pane1 = createBorderedPane(circ1);
        StackPane pane2 = new StackPane(circ2);
        StackPane pane3 = new StackPane(circ3);
        StackPane pane4 = new StackPane(circ4);
        
        //Adds all Stackpanes to main container and creates scene.
        root.getChildren().addAll(pane1, pane2, pane3, pane4);
        Scene scene = new Scene(root, 300, 300);
        
        //Connects program to CSS file.
        String css = getClass().getResource("/mystyle.css").toExternalForm();
        scene.getStylesheets().add(css);
        
        //Finishes setting up the scene and title and then displays them.
        stage.setTitle("Module 7 Programming Assignment");
        stage.setScene(scene);
        stage.show();
    }
    
    /* Method to add borders to one StackPane. */
    private StackPane createBorderedPane(Circle circle) {
        StackPane pane = new StackPane(circle);
        pane.getStyleClass().add("border");
        return pane;
    }
    
    /* MAIN METHOD */
    public static void main(String[] args) {
        launch(); //Launches the JavaFX Program.
    }
}