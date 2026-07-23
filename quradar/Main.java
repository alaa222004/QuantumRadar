package quradar;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
public class Main {
    public static void main(String[] args) {

        // Configure the rule set. Adding a new rule here (or via addRule)
        // never requires touching the QuRadar class itself.
        QuRadar radar = new QuRadar(Arrays.asList(
                new SeatbeltRule(100),
                new SpeedLimitRule(CarType.TRUCK, 60, 300),
                new SpeedLimitRule(CarType.PRIVATE, 80, 300),
                new SpeedLimitRule(CarType.BUS, 70, 300)
        ));

        // A private car speeding AND without a seatbelt -> matches the
        // exact example in the spec.
        radar.processObservation(new Observation(
                "ABC1234", LocalDateTime.now(), CarType.PRIVATE, 94, false));

        // A truck speeding only.
        radar.processObservation(new Observation(
                "TRK5566", LocalDateTime.now(), CarType.TRUCK, 75, true));

        // A fully compliant bus -> no fine should be generated.
        radar.processObservation(new Observation(
                "BUS0007", LocalDateTime.now(), CarType.BUS, 65, true));

        // Same private car plate offending again later -> totals should accumulate.
        radar.processObservation(new Observation(
                "ABC1234", LocalDateTime.now(), CarType.PRIVATE, 85, true));

        System.out.println("=== All possible fines (plate -> total) ===");
        for (Map.Entry<String, Double> entry : radar.getAllPossibleFines().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().intValue() + " EGP");
        }

        System.out.println();
        System.out.println("=== Violated rules count ===");
        for (Map.Entry<String, Integer> entry : radar.getAllViolatedRulesWithCount().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}