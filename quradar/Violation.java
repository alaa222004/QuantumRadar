package quradar;
public class Violation{

    private final String description;
    private final String ruleName;
    private final double fee;

public Violation(String ruleName, String description, double fee) {
    this.ruleName = ruleName;
    this.description = description;
    this.fee=fee;

}

public String getDescription()
{
    return description;

}

public String getRuleName()
{
    return ruleName;
}

public double getFee()
{
return fee;
}

@Override
public String toString()
{
    return description +":" +(int) fee + "EGP";
}
}