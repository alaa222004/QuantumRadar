package quradar;
import java.time.LocalDateTime;
 
public class Observation {
    private final String plateNumber;
    private final LocalDateTime date;
    private final CarType carType;
    private final double speed;
    private final boolean seatbeltFastened;
 
    public Observation(String plateNumber, LocalDateTime date, CarType carType, double speed, boolean seatbeltFastened) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }
 
    public CarType getCarType() {
        return carType;
    }
 
    public String getPlateNumber() {
        return plateNumber;
    }
 
    public LocalDateTime getDate() {
        return date;
    }
 
    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
 
    public double getSpeed() {
        return speed;
    }
}