package Statistics;
import java.util.List;
import Simulation.SimulationResult;
public class SimulationAnalyer {
    
    private final List<SimulationResult> simulationResults;

    public SimulationAnalyer(List<SimulationResult> simulationResults) {

        this.simulationResults = simulationResults;
    }

    public void analyze() {

        int day = 1;
        int successfulDays = 0;
        int totalCustomers = 0;
        int totalHandledCustomers = 0;
        int totalFailedCustomers = 0;
        long totalValueRemoved = 0;

        for (SimulationResult result : simulationResults) {

            System.out.printf("Day %d | Customer queue: %s%n",
                day, result.customerQueuePreview()
            );

            System.out.printf("Customers: %d total | %d handled | %d failed%n",
                result.totalCustomers(),
                result.handledCustomers(),
                result.failedCustomers()
            );

            System.out.println("Register start: " + result.registerStartState());
            System.out.println("Register end: " + result.registerEndState());

            System.out.printf("Value removed: %d | Value left in register: %d%n",
                result.valueRemoved(),
                result.valueLeft()
            );

            System.out.println("------------------------------------------------");

            if (result.failedCustomers() == 0) successfulDays++;

            totalCustomers += result.totalCustomers();
            totalHandledCustomers += result.handledCustomers();
            totalFailedCustomers += result.failedCustomers();
            totalValueRemoved += result.valueRemoved();

            day++;
        }

        var totalDays = simulationResults.size();

        var valueLeft = simulationResults.isEmpty()
            ? 0
            : simulationResults.get(totalDays - 1).valueLeft();

        System.out.println("SIMULATION SUMMARY");

        System.out.printf("Days: %d total | %d successful | %d failed | %.2f%% success rate%n",
            totalDays,
            successfulDays,
            totalDays - successfulDays,
            calculatePercentage(successfulDays, totalDays)
        );

        System.out.printf("Customers: %d total | %d handled | %d failed | %.2f%% success rate | %.2f per day%n",
            totalCustomers,
            totalHandledCustomers,
            totalFailedCustomers,
            calculatePercentage(totalHandledCustomers, totalCustomers),
            totalDays == 0 ? 0.0 : (double) totalCustomers / totalDays
        );

        System.out.printf("Money: %d removed | %d left | %d total%n",
            totalValueRemoved,
            valueLeft,
            totalValueRemoved + valueLeft
        );

        System.out.println("------------------------------------------------");
        System.out.println("------------------------------------------------");
    }

    private double calculatePercentage(int part, int total) {

        return total == 0 ? 0.0 : (double) part / total * 100;
    }
}
