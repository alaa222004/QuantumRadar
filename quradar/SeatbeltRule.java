package quradar;
 
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
public class SeatbeltRule implements ViolationRule {
    private static final String RULE_NAME = "SEATBELT";
 
    private final double fee;
 
    public SeatbeltRule(double fee) {
        this.fee = fee;
    }
 
    @Override
    public List<Violation> evaluate(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            List<Violation> violations = new ArrayList<>();
            violations.add(new Violation(RULE_NAME, "Seatbelt not fastened", fee));
            return violations;
        }
        return Collections.emptyList();
    }
}
