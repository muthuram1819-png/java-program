package polymorphism;

class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing...");
    }
}

class PetrolCar extends Vehicle {

    
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    
    public double calculateMileage() {
        return 18.5;  // km/litre
    }


    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    
    public double calculateMileage() {
        return 5.5;  // km/kWh
    }

    
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    
    public void startEngine() {
        System.out.println("Petrol and Electric power activated");
    }

    
    public double calculateMileage() {
        return 25.0;  // illustrative mileage
    }

    
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Main5 {

    static void showVehicle(Vehicle v) {

        v.startEngine();

        System.out.println("Mileage: " + v.calculateMileage());

        v.displayVehicleDetails();

        v.serviceVehicle();

        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        Vehicle v1 = new PetrolCar();
        Vehicle v2 = new ElectricCar();
        Vehicle v3 = new HybridCar();

        showVehicle(v1);
        showVehicle(v2);
        showVehicle(v3);
    }
}