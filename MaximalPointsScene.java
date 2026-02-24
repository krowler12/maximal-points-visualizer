/*
 * Miguel Antivero
 * Project = Find maximal points set
 * This class is the main class that defines the scene that contains
 * the pane which is created with initial set of points that are read 
 * in from a file called "points.txt" in the main method.
 *  !!Please change file path before running code!!x
 */
package project2;

import javafx.application.Application;
import java.io.*;
import java.util.*;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MaximalPointsScene extends Application {
    @Override
    public void start(Stage mainStage) throws FileNotFoundException {
    	//Array list to store point coordinates found on file
    	ArrayList<Point> pointList = new ArrayList<>();
    	//Change directory path to own before running this program
    	String directory = "/Users/miguelantivero/Documents/points.txt";
        Scanner scanner = new Scanner(new File(directory));
        //Iterate until no more double values are found
        while (scanner.hasNextDouble()) {
        	//Assign first number to x value (x coordinates)
        	double x = scanner.nextDouble();
        	//Assign second number to y value (y coordinates)
        	double y = scanner.nextDouble();
        	//Add point to array list
        	pointList.add(new Point(x, y));
        }
        scanner.close();
        //Create main pane to display the points and lines
        MaximalPointsPane pane = new MaximalPointsPane(pointList);

        //Create main scene to dimensions 500x500 pixels
        Scene scene = new Scene(pane, 500, 500);
        mainStage.setScene(scene);
        //Set title of scene, show and unable resize of screen
        mainStage.setTitle("Project 2");
        mainStage.show();
        mainStage.setResizable(false);
    }
    //Main method to call start method to launch javaFX application
    public static void main(String[] args) {
        //Launch the JavaFX application
        launch(args);
    }
}