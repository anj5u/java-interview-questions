package simplejava;

public class Car {
    public void drivefast() {
        System.out.println("drive fast");
    }

    public void driveslow() {
        System.out.println("drive slow");
    }

    public void applyBrakes() {  // Renamed method from break() to applyBrakes()
        System.out.println("apply the brakes");
    }

    public static void main(String[] args) {
        // You can instantiate a Car object and call its methods hereCar 
    Car	myCar = new Car();   // Create an instance (object) of the Car class
    	myCar.drivefast();       // Call the drivefast() method on the myCar object
    	myCar.driveslow();       // Call the driveslow() method on the myCar object
    	myCar.applyBrakes();     // Call the applyBrakes() method on the myCar object

     }
}