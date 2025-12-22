import java.util.*;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\n1. Print all vehicles\n2. Add new car\n3. Add new bus");
            System.out.println("4. Total insurance fees\n5. Show vehicles older than N");
            System.out.println("6. Perform service\n7. Quit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    if (vehicles.isEmpty()) System.out.println("No vehicles in the fleet");
                    else vehicles.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Model, Year, Price, Doors: ");
                    vehicles.add(new Car(scanner.next(), scanner.nextInt(), scanner.nextDouble(), scanner.nextInt()));
                }
                case 3 -> {
                    System.out.print("Model, Year, Price, Capacity: ");
                    vehicles.add(new Bus(scanner.next(), scanner.nextInt(), scanner.nextDouble(), scanner.nextInt()));
                }
                case 4 -> {
                    double total = 0;
                    for (Vehicle v : vehicles) total += v.calculateInsuranceFee();
                    System.out.println("Total: " + total);
                }
                case 5 -> {
                    System.out.print("Current year and N: ");
                    int curr = scanner.nextInt(), n = scanner.nextInt();
                    for (Vehicle v : vehicles) if (v.getAge(curr) > n) System.out.println(v);
                }
                case 6 -> {
                    for (Vehicle v : vehicles) v.performService();
                }
                case 7 -> System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}