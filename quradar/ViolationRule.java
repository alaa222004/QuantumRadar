package  quradar;
import java.util.List;
public  interface ViolationRule
{
      List<Violation> evaluate(Observation observation);

}