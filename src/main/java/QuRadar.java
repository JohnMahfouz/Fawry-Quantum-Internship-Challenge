import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuRadar {

    private final List<Rule> rules = new ArrayList<>();
    private final List<Fine> fines = new ArrayList<>();
    private final Map<String, Integer> ruleCounts = new HashMap<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            List<Violation> found = rule.evaluate(observation);
            if (!found.isEmpty()) {
                violations.addAll(found);
                String ruleName = rule.getName();

                if (ruleCounts.containsKey(ruleName)) {
                    int count = ruleCounts.get(ruleName);
                    ruleCounts.put(ruleName, count + found.size());
                } else {
                    ruleCounts.put(ruleName, found.size());
                }
            }
        }

        if (!violations.isEmpty()) {
            Fine fine = new Fine(observation.getPlate(), violations);
            fine.print();
            fines.add(fine);
        }
    }

    public Map<String, Double> getAllPossibleFines() {
        Map<String, Double> totals = new HashMap<>();

        for (Fine fine : fines) {
            String plate = fine.getPlate();
            double amount = fine.getTotal();

            if (totals.containsKey(plate)) {
                double current = totals.get(plate);
                totals.put(plate, current + amount);
            } else {
                totals.put(plate, amount);
            }
        }

        return totals;
    }

    public Map<String, Integer> getAllViolatedRules() {
        return new HashMap<>(ruleCounts);
    }
}