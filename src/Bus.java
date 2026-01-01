public class Bus extends Vehicle{
    int passengerCapacity;


    public int getNumberOfDoors() {
        return passengerCapacity;
    }

     Bus(String model, int year, double basePrice, int passengerCapacity){
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }
    @Override
    public double calculateInsuranceFee(){
        int age = getAge(2025);
        return getBasePrice() * 0.10 + age*0.03;
    }
}
