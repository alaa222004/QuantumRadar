package quradar;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
 
public class Fine   {
    private final String plateNumber;
    private final double totalAmount;
    private final LocalDateTime date;
    private final List<Violation> violations;
 
    public Fine(String plateNumber, LocalDateTime date, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.violations = Collections.unmodifiableList(violations);
        double sum = 0;
        for (Violation v : violations) {
            sum += v.getFee();
        }
        this.totalAmount = sum;
    }
 
    public String getPlateNumber() {
        return plateNumber;
    }
 
    public double getTotalAmount() {
        return totalAmount;
    }
 
    public LocalDateTime getDate() {
        return date;
    }
 
    public List<Violation> getViolations() {
        return violations;
    }
 
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Traffic for car ").append(plateNumber).append("\n");
        sb.append("Total amount: ").append((int) totalAmount).append(" EGP\n");
        sb.append("Violations:");
        for (Violation v : violations) {
            sb.append("\n").append(v);
        }
        return sb.toString();
    }
}
 