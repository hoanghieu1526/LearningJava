package carmanager;

public class Car {

    String Colour;
    int EnginePower;
    boolean Convertible;
    boolean ParkingBrake;

    public Car() {

    }

    public Car(String Colour, int EnginePower, boolean Convertible, boolean ParkingBrake) {
        this.Colour = Colour;
        this.EnginePower = EnginePower;
        this.Convertible = Convertible;
        this.ParkingBrake = ParkingBrake;
    }

    public String getColour() {
        return Colour;
    }

    public int getEnginePower() {
        return EnginePower;
    }

    public boolean isConvertible() {
        return Convertible;
    }

    public boolean isParkingBrake() {
        return ParkingBrake;
    }

    public void setColour(String Colour) {
        this.Colour = Colour;
    }

    public void setEnginePower(int EnginePower) {
        this.EnginePower = EnginePower;
    }

    public void setConvertible(boolean Convertible) {
        this.Convertible = Convertible;
    }

    public void setParkingBrake(boolean ParkingBrake) {
        this.ParkingBrake = ParkingBrake;
    }

    public void pressStartButton() {
        System.out.println("You have pressed the start button");
    } //end pressStartButton

    public void pressAcceleratorButton() {
        System.out.println("You have pressed the Accelerator button");
    } //end pressAcceleratorButton

    public void output() {
        System.out.println("Colour of the car is " + getColour());
        System.out.println("EnginePower of the car is "+getEnginePower());
        System.out.println("is Convertible "+isConvertible());
        System.out.println("is ParkingBrake "+isParkingBrake());
    }

} //end class
