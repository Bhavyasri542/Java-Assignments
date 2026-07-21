// Parent class
class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}
// Child 
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}
// Grandchild 
class SportsCar extends Car {
    void speed() {
        System.out.println("Sports car is very fast");
    }
    // Main 
    public static void main(String[] args) {
        SportsCar s = new SportsCar();
        s.start();
        s.drive();
        s.speed();
    }
}