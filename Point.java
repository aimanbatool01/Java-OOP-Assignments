//Handout
public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }
    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public boolean equals(Object other) {
        if (!(other instanceof Point)) {
            return false;
        }
        Point p = (Point) other;
        return this.x == p.x && this.y == p.y;
    }
    public int hashCode() {
        return x * 31 + y;
    }
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}