public class NewCar extends NewVehicle implements Servicable{
    int numberOfDoors;


    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public NewCar(String model, int year, double basePrice, int numberOfDoors){
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }
    @Override
    public double calculateInsuranceFee(){
        return getBasePrice() * 0.05;
    }

    @Override
    public int getServiceIntervalKm(){
        return 5000;
    }
    @Override
    public void performService(){
        System.out.print("You need inspection");
    }
}
