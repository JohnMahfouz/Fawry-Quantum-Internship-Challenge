import java.util.ArrayList;
import java.util.List;

class SeatbeltRule implements Rule {

    private final double fine;

    SeatbeltRule(double fine) {
        this.fine = fine;
    }

    @Override
    public String getName() {
        return "SEATBELT";
    }

    @Override
    public List<Violation> evaluate(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        if (!observation.isSeatbeltOn()) {
            violations.add(new Violation("Seatbelt not fastened", fine));
        }

        return violations;
    }
}