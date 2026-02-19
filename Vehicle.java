import java.util.Scanner;

class Vehicle {
    private String brand;
    private String model;
    private int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

class Car extends Vehicle {
    private String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fuel type: " + fuelType);
    }
}

public class Showroom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter car brand: ");
        String brand = input.nextLine();
        
        System.out.print("Enter car model: ");
        String model = input.nextLine();
        
        System.out.print("Enter car year: ");
        int year = input.nextInt();
        
        System.out.print("Enter fuel type: ");
        String fuelType = input.nextLine();
        
        Car car1 = new Car(brand, model, year, fuelType);
        
        System.out.println("\nCar Details:");
        car1.displayDetails();
        
        input.close();
    }
}

