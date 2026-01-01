public class NewBus extends NewVehicle {
    int passengerCapacity;


    public int getNumberOfDoors() {
        return passengerCapacity;
    }

     NewBus(String model, int year, double basePrice, int passengerCapacity){
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }
    @Override
    public double calculateInsuranceFee(){
        int age = getAge(2025);
        return getBasePrice() * 0.10 + age*0.03;
    }
    @Override
    public int getServiceIntervalKm(){
        return 10000;
    }
    @Override
    public void performService(){
        System.out.print("You need to refuel");
    }
}
