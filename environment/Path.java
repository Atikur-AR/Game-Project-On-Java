
package Game_Project.environment;

import java.awt.Point;

public class Path {

    // Store all waypoints of a path
    private final Point[] waypoints;

    // Constructor
    public Path(Point... waypoints) {

        this.waypoints = new Point[waypoints.length];

        for (int i = 0; i < waypoints.length; i++) {

            this.waypoints[i] = new Point(waypoints[i]);
        }
    }

    // Return total number of waypoints
    public int getPointCount() {

        return waypoints.length;
    }

    // Return a waypoint at a specific index
    public Point getPoint(int index) {

        return new Point(waypoints[index]);
    }
}
