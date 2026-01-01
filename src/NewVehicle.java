public abstract class NewVehicle implements Servicable{
    private int id;
    private static int idGen;
    private String model;
    private int year;
    private double basePrice;

    public NewVehicle(String model, int year, double Price) {
        id = idGen;
        idGen++;
        setModel(model);
        setYear(year);
        setPrice(Price);
    }
    public void setModel(String model){
        if(model == null || model.isEmpty()){
            throw new IllegalArgumentException("Model mustn't be null");
        }
        this.model = model;
    }
    public void setYear(int year){
        if(year < 1900 || year > 2025){
            throw new IllegalArgumentException("Year must be between 1900 and 2025");
        }
        this.year = year;
    }
    public void setPrice(double Price){
        if(Price <= 0){
            throw new IllegalArgumentException("Model mustn't be null");
        }
        this.basePrice = Price;
    }
    public int getAge(int currentYear){
        return currentYear - year;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public int getYear() {
        return year;
    }
    public abstract double calculateInsuranceFee();


    @Override
    public abstract void performService();

    @Override
    public abstract int getServiceIntervalKm() ;

    @Override
    public String toString(){
        return "Vehicle{id=" + id +
                ", model='" + model  +
                ", year=" + year +
                ", basePrice=" + basePrice +
                '}';
    }
}
