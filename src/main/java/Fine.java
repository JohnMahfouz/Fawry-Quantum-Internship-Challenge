import java.util.List;

public class Fine {

    private final String plate;
    private final List<Violation> violations;

    public Fine(String plate, List<Violation> violations) {
        this.plate = plate;
        this.violations = violations;
    }

    public String getPlate() {
        return plate;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public double getTotal() {
        double total = 0;
        for (Violation violation : violations) {
            total += violation.getAmount();
        }
        return total;
    }

    public void print() {
        System.out.println("Traffic for car " + plate);
        System.out.println("Total amount: " + (int) getTotal() + " EGP");
        System.out.println("Violations:");
        for (Violation violation : violations) {
            System.out.println("- " + violation.getDescription() + " : " + (int) violation.getAmount() + " EGP");
        }
    }
}