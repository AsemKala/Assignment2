public class Car extends Vehicle{
    int numberOfDoors;


    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public Car(String model, int year, double basePrice, int numberOfDoors){
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public double calculateInsuranceFee(){
        return getBasePrice() * 0.05;
    }
}
