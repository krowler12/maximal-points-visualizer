/*
 * Miguel Antivero
 * Project = Find maximal points set
 * This class creates an object *Point*, it creates two instance variables
 * of type double that represent the x and y coordinates of the point. It 
 * is an immutable class that implements the Comparable interface.
 */
package project2;

class Point implements Comparable<Point> {
    final double x, y;
    
    //Constructor to initialize x and y coordinates.
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    //Method to get x value
    public double getX() {
        return x;
    }
    //Method to get y value
    public double getY() {
        return y;
    }

    //Method to check if this point is below and to the left of second point.
    public boolean isBelowAndLeft(Point secondPoint) {
    	if (this.y < secondPoint.y || (this.y == secondPoint.y && this.x < secondPoint.x)) {
    		return true;
    	} else {
    		return false;
    	}
    }

    //Method to compare x coordinates of two points. 
    @Override
    public int compareTo(Point otherPoint) {
        return Double.compare(this.x, otherPoint.x);
    }
}