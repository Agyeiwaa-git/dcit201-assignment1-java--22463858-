// LUKEISHIA OSEI AGYEIWAA, 22463858 , Q2//
public class VehicleTest {
  public static void main(String[] args) {
    Vehicle[] vehicles = {
        new Trotro("GT-1234-24", 15, 5.00, "Madina - Circle"),
        new Taxi("AM-5678-23", 10.00, true),
        new IntercityBus("AS-9012-22", 45, 20.00, "STC"),
        new VipBus("AJ-3456-25", 32, 25.00, "VIP Jeoun", true)
    };

    double distance = 20.0;

    for (Vehicle v : vehicles) {
      System.out.println(v.getDetails());
      System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distance, v.calculateFare(distance));
    }
  }
}
