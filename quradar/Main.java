package quradar;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
public class Main {
    public static void main(String[] args) {

      
        QuRadar radar = new QuRadar(Arrays.asList(
                new SeatbeltRule(100),
                new SpeedLimitRule(CarType.TRUCK, 60, 300),
                new SpeedLimitRule(CarType.PRIVATE, 80, 300),
                new SpeedLimitRule(CarType.BUS, 70, 300)
        ));

       
        radar.processObservation(new Observation(
                "ABC1234", LocalDateTime.now(), CarType.PRIVATE, 94, false));

      
        radar.processObservation(new Observation(
                "TRK5566", LocalDateTime.now(), CarType.TRUCK, 75, true));


        radar.processObservation(new Observation(
                "BUS0007", LocalDateTime.now(), CarType.BUS, 65, true));

      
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