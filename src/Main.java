public class Main {

    public static void main(String[] args) {
        // phase I: constructor & basic behaviors
        System.out.println("[Phase I: Constructor & Basic Behaviors ]");
        Car myCar = new Car("Toyota", "Camry", 2023, "blue", 5);
        System.out.println("Created car: " + myCar.getClass().getSimpleName());
        
        // test sell method
        myCar.sell("Ali");
        System.out.println("Car sold to Ali");
        
        myCar.sell("Mohammed");
        System.out.println("Car sold to Mohammed");
        
        // test paint method
        myCar.paint("red");
        // myCar.color = "red"; 
        System.out.println("Car painted red");
        
        System.out.println("\n[Phase II: Engine & Movement Controls]");
        // test park 
        System.out.println("Attempting to park (car not running):");
        myCar.park();
        
        // test driveTo 
        System.out.println("Attempting to drive to 'Store' (car not running):");
        // myCar.driveTo("Store"); 
        boolean drove = myCar.driveTo("Store");
        System.out.println("Drive successful: " + drove);
        
        // test start
        myCar.start();
        // myCar.running = true;
        System.out.println("Car started");
        
        // test driveTo 
        System.out.println("Attempting to drive to 'Store' (car running):");
        drove = myCar.driveTo("Store");
        System.out.println("Drive successful: " + drove);
        
        // test park
        System.out.println("Attempting to park (car running):");
        boolean parked = myCar.park();
        System.out.println("Park successful: " + parked);
        
        // test off
        myCar.off();
        System.out.println("Car turned off");
        
        System.out.println("\n[Phase III: Passenger System]");
        // start car for passenger operations
        myCar.start();
        System.out.println("Car started for passenger operations");
        
        //  pickUp
        System.out.println("\nAttempting to pick up 'Ahmed':");
        boolean pickedUp = myCar.pickUp("Ahmed");
        System.out.println("Pick up successful: " + pickedUp);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        System.out.println("\nAttempting to pick up 'Hashim':");
        pickedUp = myCar.pickUp("Hashim");
        System.out.println("Pick up successful: " + pickedUp);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        System.out.println("\nAttempting to pick up 'Salman':");
        pickedUp = myCar.pickUp("Salman");
        System.out.println("Pick up successful: " + pickedUp);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        System.out.println("\nAttempting to pick up 'Ali':");
        pickedUp = myCar.pickUp("Ali");
        System.out.println("Pick up successful: " + pickedUp);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        //  dropOff
        System.out.println("\nAttempting to drop off 'Hashim':");
        boolean droppedOff = myCar.dropOff("Hashim");
        System.out.println("Drop off successful: " + droppedOff);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        //  dropOff with non-existent passenger
        System.out.println("\nAttempting to drop off 'Mohammed' (not in car):");
        droppedOff = myCar.dropOff("Mohammed");
        System.out.println("Drop off successful: " + droppedOff);
        System.out.println("Passenger count: " + myCar.passengerCount());
        
        //  pickUp when car is off ..fail
        System.out.println("\nTurning car off...");
        myCar.off();
        System.out.println("Attempting to pick up 'Ahmed' (car not running):");
        pickedUp = myCar.pickUp("Ahmed");
        System.out.println("Pick up successful: " + pickedUp);
    }
    
}
