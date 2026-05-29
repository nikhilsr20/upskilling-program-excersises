class Car {
    String make;
    String model;
    int year;

    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(year + " " + make + " " + model);
    }
}

public class Main {
    public static void main(String[] args) {
        Car firstCar = new Car("Toyota", "Corolla", 2022);
        Car secondCar = new Car("Honda", "City", 2023);

        firstCar.displayDetails();
        secondCar.displayDetails();
    }
}
