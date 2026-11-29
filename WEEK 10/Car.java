//Handout
public class Car implements Cloneable {

    private String model;
    private Driver driver;
    private int[] speedHistory;
    public Car(String model, String driverName, int driverId) {
        this.model = model;
        this.driver = new Driver(driverName, driverId);
        this.speedHistory = new int[2];
    }
    public void drive() {
        System.out.println(model + " is driving.");
    }
    public void drive(int speed) {
        this.speedHistory[0] = speed;
    }
    public void setSpeed(int index, int speed) {
        this.speedHistory[index] = speed;
    }
    public int getSpeed(int index) {
        return this.speedHistory[index];
    }
    public Car clone() throws CloneNotSupportedException {
        return (Car) super.clone();
    }
    public Car deepCopy() {
    Car copy = new Car(this.model, "temp", 0);
    copy.driver = new Driver(this.driver);
    copy.speedHistory = this.speedHistory.clone();
    return copy;
    }
    public String toString() {
        return "Model: " + this.model + ", " + this.driver;
    }
}