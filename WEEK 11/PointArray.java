//Handout
public class PointArray implements Cloneable {
    private Point[] points;

    public PointArray(Point[] points) {
        this.points = points;
    }
    public Point getPoint(int index) {
        return points[index];
    }
    public PointArray clone() throws CloneNotSupportedException {
        PointArray copy = (PointArray) super.clone();
        copy.points = points.clone();
        return copy;
    }
    public PointArray deepCopy() {
        Point[] newArray = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            newArray[i] = new Point(points[i]);
        }
        return new PointArray(newArray);
    }
    public String toString() {
        String result = "";
        for (int i = 0; i < points.length; i++) {
            result = result + points[i] + " ";
        }
        return result;
    }
}