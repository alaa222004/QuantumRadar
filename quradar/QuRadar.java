package quradar;
 
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
 
public class QuRadar {
 
    private final List<ViolationRule> rules;
    private final List<Fine> issuedFines = new ArrayList<>();
 
    public QuRadar(List<ViolationRule> rules) {
        this.rules = new ArrayList<>(rules);
    }
 
    /** Allows registering more rules later without recreating the radar. */
    public void addRule(ViolationRule rule) {
        this.rules.add(rule);
    }
 
    public Optional<Fine> processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();
        for (ViolationRule rule : rules) {
            violations.addAll(rule.evaluate(observation));
        }
 
        if (violations.isEmpty()) {
            return Optional.empty();
        }
 
        Fine fine = new Fine(observation.getPlateNumber(), observation.getDate(), violations);
        issuedFines.add(fine);
        System.out.println(fine);
        System.out.println();
        return Optional.of(fine);
    }
 
    public Map<String, Double> getAllPossibleFines() {
        Map<String, Double> totals = new LinkedHashMap<>();
        for (Fine fine : issuedFines) {
            totals.merge(fine.getPlateNumber(), fine.getTotalAmount(), Double::sum);
        }
        return totals;
    }
 
    public Map<String, Integer> getAllViolatedRulesWithCount() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (Fine fine : issuedFines) {
            for (Violation violation : fine.getViolations()) {
                counts.merge(violation.getRuleName(), 1, Integer::sum);
            }
        }
        return counts;
    }
 
    public List<Fine> getIssuedFines() {
        return new ArrayList<>(issuedFines);
    }
}