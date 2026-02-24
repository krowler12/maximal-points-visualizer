/*
 * Miguel Antivero
 * Project = Find maximal points set
 * This class extends javaFX pane. This class has a constructor that displays
 * and draws the current set of maximal points. The constructor also handles 
 * mouse input from user. It has two additional methods, the first one is a 
 * private event handler that determines if user wants to add or remove point.
 * The second method helps to recompute and draw set of maximal points upon the 
 * user adding or removing points.
 */
package project2;

import javafx.scene.layout.Pane;
import java.util.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

class MaximalPointsPane extends Pane {
    private ArrayList<Point> pointList;

    //Constructor, supplied array list to determine maximal set of points. 
    public MaximalPointsPane(ArrayList<Point> points) {
        this.pointList = points;
        //Calls "findAndDraw" method to display initial set of maximal points
        findAndDraw();
        //Calls mouse event handler method to add and remove points
        setOnMouseClicked(e -> handleMouseClick(e, points));
    }
    
    //Private event handler method that handles mouse clicks.
    //Left click to add a point and Right click to remove. 
    private void handleMouseClick(MouseEvent e, ArrayList<Point> pointList) {
        if (e.getButton() == MouseButton.PRIMARY) {
            //Create a new point and add it to the list
            Point newPoint = new Point(e.getX(), e.getY());
            pointList.add(newPoint);
        } else if (e.getButton() == MouseButton.SECONDARY) {
            //Remove point from array list if coordinates are within tolerance (5 pixels)
        	int tolerance = 5;
            pointList.removeIf(point -> Math.abs(point.getX() - e.getX()) < tolerance &&
            		Math.abs(point.getY() - e.getY()) < tolerance);
        }
        // Recompute and redraw the set of maximal points
        findAndDraw();
    }
    
    //Private method that finds the maximal set and draws the lines that connects them. 
    private void findAndDraw() {
        //Clear any previously drawn points or lines
        getChildren().clear();
        //Sort list of points in ascending x coordinates order
        Collections.sort(pointList);
        //Array to store current set of maximal points
        ArrayList<Point> maximalPoints = new ArrayList<>();
        //Initialize highest point to draw line
        Point highestPoint = null;
        
        for (Point p : pointList) {
            //Check if the current point is the highest in list
            if (highestPoint == null || p.getY() < highestPoint.getY()) {
                highestPoint = p;
            }

            //Iterate through maximalPoints to find maximal points in reverse order
            for (int i = maximalPoints.size() - 1; i >= 0; i--) {
                Point lastPoint = maximalPoints.get(i);
                if (!lastPoint.isBelowAndLeft(p)) {
                    //Remove points that are not below and left of the current point
                    maximalPoints.remove(i);
                } else {
                    //Break loop if maximal point is found
                    break;
                }
            }
            //Add current point to maximalPoints array list
            maximalPoints.add(p);
            //Draw circle for the current point
            Circle circle = new Circle(p.getX(), p.getY(), 5);
            getChildren().add(circle);
        }
        
        //Find the lowest and farthest right point in the set of maximal points
        Point lowestRightPoint = null;
        for (Point p : maximalPoints) {
            if (lowestRightPoint == null || (p.getY() > lowestRightPoint.getY() || 
            		(p.getY() == lowestRightPoint.getY() && p.getX() > lowestRightPoint.getX()))) {
                lowestRightPoint = p;
            }
        }

        //Draw line from highest point to the left side of the scene
        if (highestPoint != null) {
            Line lineHighestToLeft = new Line(highestPoint.getX(), highestPoint.getY(), 0, highestPoint.getY());
            getChildren().add(lineHighestToLeft);
        }
        //Draw line from the lowest right point to the bottom of the scene
        if (lowestRightPoint != null) {
            Line lineLowestRightToBottom = new Line(lowestRightPoint.getX(), lowestRightPoint.getY(), lowestRightPoint.getX(), 500);
            getChildren().add(lineLowestRightToBottom);
        }

        //Create iterator to traverse elements in list sequentially
        Iterator<Point> iterator = maximalPoints.iterator();
        //Get first point
        Point p1 = iterator.next();

        //Iterate over the remaining points in array maximalPoints
        while (iterator.hasNext()) {
            //Get next point
            Point p2 = iterator.next();
            //Draw vertical line. Connect y coordinates of p1 to p2
            Line lineVertical = new Line(p1.getX(), p1.getY(), p1.getX(), p2.getY());
            getChildren().add(lineVertical);
            
            //Draw horizontal line. Connect x coordinates of p1 to p2
            Line lineHorizontal = new Line(p1.getX(), p2.getY(), p2.getX(), p2.getY());
            getChildren().add(lineHorizontal);
            //Move to the next pair of points
            p1 = p2;
        }
    }
}