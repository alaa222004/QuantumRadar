package quradar;

import java.util.ArrayList;
import java.util.List;
public class SpeedLimitRule implements ViolationRule {
    private static final String RULE_NAME = "SPEED_LIMIT";

    private final CarType carType;
    private final double maxSpeed;
    private final double fee;

    public SpeedLimitRule(CarType carType, double maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public List<Violation> evaluate(Observation observation) {
        List<Violation> violations = new ArrayList<>();
        if (observation.getCarType() == carType && observation.getSpeed() > maxSpeed) {
            String description = String.format(
                    "speed of %.0f exceeded max allowed %.0f",
                    observation.getSpeed(), maxSpeed);
            violations.add(new Violation(RULE_NAME, description, fee));
        }
        return violations;
    }
}