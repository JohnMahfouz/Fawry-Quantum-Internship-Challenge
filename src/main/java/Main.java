import java.time.LocalDate;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        radar.addRule(new SpeedLimitRule(Map.of(CarType.TRUCK, 60.0, CarType.PRIVATE, 80.0, CarType.BUS, 70.0), 300));

        radar.addRule(new SeatbeltRule(100));

        radar.processObservation(new Observation("Test 1", LocalDate.now(), CarType.PRIVATE, 81, false));

        System.out.println();

        radar.processObservation(new Observation("Test 2", LocalDate.now(), CarType.TRUCK, 55, true));

        radar.processObservation(new Observation("Test 3", LocalDate.now(), CarType.TRUCK, 70, true));

        System.out.println();

        radar.processObservation(new Observation("Test 4", LocalDate.now(), CarType.BUS, 65, false));

        System.out.println("\nAll fines");
        for (Map.Entry<String, Double> entry : radar.getAllPossibleFines().entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue().intValue() + " EGP");
        }

        System.out.println("\nViolated rules count");
        for (Map.Entry<String, Integer> entry : radar.getAllViolatedRules().entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
    }
}