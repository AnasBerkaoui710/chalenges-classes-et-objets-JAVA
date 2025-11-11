public class Car {
    String brand;
    String model;
    int year;


    Car() {
        String brand = "unknown";
        String model = "unknown";
        int year = 0;
    }

    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;

    }

    void displayCar() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);

    }
}
