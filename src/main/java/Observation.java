import java.time.LocalDate;

public class Observation {

    private final String plate;
    private final LocalDate date;
    private final CarType type;
    private final double speed;
    private final boolean seatbeltOn;

    public Observation(String plate, LocalDate date, CarType type,
                       double speed, boolean seatbeltOn) {
        this.plate = plate;
        this.date = date;
        this.type = type;
        this.speed = speed;
        this.seatbeltOn = seatbeltOn;
    }

    public String getPlate() {
        return plate;
    }

    public LocalDate getDate() {
        return date;
    }

    public CarType getType() {
        return type;
    }

    public double getSpeed() {
        return speed;
    }

    public boolean isSeatbeltOn() {
        return seatbeltOn;
    }
}