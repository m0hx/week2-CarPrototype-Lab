import java.util.ArrayList;
import java.util.List;

public class Car {
    // phase I: constructor parameters
    private String make;
    private String model;
    private int year;
    private String color;
    private int seats;
    
    // phase I: default constructor values
    private List<String> previousOwners;
    private String owner;
    private boolean running;
    
    // phase III: additional constructor parameter
    private List<String> passengers;
    
    // constructor
    public Car(String make, String model, int year, String color, int seats) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.seats = seats;
        this.previousOwners = new ArrayList<>();
        this.owner = "manufacturer";
        this.running = false;
        this.passengers = new ArrayList<>();
    }
    
    // phase I: sell method
    public void sell(String newOwner) {
        previousOwners.add(owner);
        owner = newOwner;
    }
    
    // phase I: paint method
    public void paint(String newColor) {
        this.color = newColor;
    }
    
    // phase II: start method
    public void start() {
        running = true;
    }
    
    // phase II: off method
    public void off() {
        running = false;
    }
    
    // phase II: driveTo method
    public boolean driveTo(String destination) {
        if (running) {
            System.out.println("driving to " + destination);
            return true;
        }
        return false;
    }
    
    // phase II: park method
    public boolean park() {
        if (!running) {
            System.out.println("parked!!");
            return true;
        }
        return false;
    }
    
    // phase III: pickUp method
    public boolean pickUp(String name) {
        // only if car is running and seats are available
        // driver takes 1 seat, so available seats = seats - 1 - passengers.size()
        if (running && (passengers.size() < seats - 1)) {
            System.out.println("driving to pick up " + name);
            passengers.add(name);
            return true;
        }
        return false;
    }
    
    // phase III: dropOff  method
    public boolean dropOff(String name) {
        // only if car is running and passenger exists
        if (running && passengers.contains(name)) {
            System.out.println("driving to drop off " + name);
            passengers.remove(name);
            return true;
        }
        return false;
    }
    
    // phase III: passengerCount method
    public int passengerCount() {
        return passengers.size();
    }
}
