import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    ArrayList<NewVehicle> vehicles = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void run(){
        boolean work = true;

        while (work){
            System.out.println("1. Print all vehicles\n" +
                    "2. Add new car\n" +
                    "3. Add new bus\n" +
                    "4. Show total yearly insurance fees\n" +
                    "5. Show vehicles older than N years\n" +
                    "6. Perform service for all vehicles\n" +
                    "7. Quit");
            String choice = scanner.nextLine();
            switch(choice){
                case "1":
                    PrintAllVehicles();
                    break;
                case "2":
                    AddNewCar();
                    break;
                case "3":
                    AddNewBus();
                    break;
                case "4":
                    ShowTotallyInsurance();
                    break;
                case "5":
                    ShowYear();
                    break;
                case "6":
                    PerformService();
                    break;
                case "7":
                    work = false;
                    break;
                default:
                    System.out.print("Incorrect command");
            }
        }
    }
    private void PrintAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }

        for (NewVehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private void AddNewCar() {
        scanner.nextLine();

        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Год выпуска: ");
        int year = scanner.nextInt();

        System.out.print("Base Price: ");
        double basePrice = scanner.nextDouble();

        System.out.print("NumberOfDoors: ");
        int doors = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new NewCar(model, year, basePrice, doors));
        System.out.println("Car was added");
    }

    private void AddNewBus() {
        scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Year: ");
        int year = scanner.nextInt();

        System.out.print("Base Price: ");
        double basePrice = scanner.nextDouble();

        System.out.print("NumberOfCapacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new NewBus(model, year, basePrice, capacity));
        System.out.println("Bus was added");
    }

    private void ShowTotallyInsurance() {
        double total = 0;

        for (NewVehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }

        System.out.println("Total: " + total);
    }

    private void ShowYear() {
        System.out.print("Year: ");
        int currentYear = scanner.nextInt();

        System.out.print("N (лет): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (NewVehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
            }
        }
    }

    private void PerformService() {
        for (NewVehicle v : vehicles) {
            v.performService();
        }
    }
}
