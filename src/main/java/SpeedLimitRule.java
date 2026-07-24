import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class SpeedLimitRule implements Rule {

    private final Map<CarType, Double> speedLimits;
    private final double fine;

    SpeedLimitRule(Map<CarType, Double> speedLimits, double fine) {
        this.speedLimits = speedLimits;
        this.fine = fine;
    }

    @Override
    public String getName() {
        return "SPEED_LIMIT";
    }

    @Override
    public List<Violation> evaluate(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        CarType type = observation.getType();
        double speed = observation.getSpeed();

        if (!speedLimits.containsKey(type)) {
            return violations;
        }

        double limit = speedLimits.get(type);

        if (speed > limit) {
            String description = "speed of " + (int) speed + " exceeded max allowed " + (int) limit;
            violations.add(new Violation(description, fine));
        }

        return violations;
    }
}