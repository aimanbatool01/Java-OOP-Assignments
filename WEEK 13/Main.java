public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.drive();
        c.stop();

        Bike b = new Bike();
        b.start();
        b.ride();
        b.stop();
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
     v1.start();
        v2.start();
    }
} 
    

