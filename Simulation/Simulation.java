package Simulation;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

import Domain.Bill;
import Domain.Customer;
import Domain.LemonadeStand;

public class Simulation {

    private final static Random RANDOM = new Random();

    private final LemonadeStand lemonadeStand;
    private final int minCustomers;
    private final int maxCustomers;
    private final int simulationDays;
    private final int valueToLeaveIn;
    private final BillWeights billWeights;

    public Simulation(
        LemonadeStand lemonadeStand, 
        int minCustomers, 
        int maxCustomers, 
        int simulationDays,
        BillWeights billWeights,
        int valueToLeaveIn,
        long seed
    ) {

        this.lemonadeStand = lemonadeStand;
        this.minCustomers = minCustomers;
        this.maxCustomers = maxCustomers;
        this.simulationDays = simulationDays;
        this.billWeights = billWeights;
        this.valueToLeaveIn = valueToLeaveIn;
        RANDOM.setSeed(seed);
    }

    //NOTE: This is very fancy. I looked it up and it's called "weighted random selection".
    private Bill pickBill() {

        var weights = billWeights.billWeights();

        double totalWeight = weights.values()
            .stream()
            .mapToDouble(Double::doubleValue)
            .sum();

        double roll = RANDOM.nextDouble(totalWeight);

        for (var entry : weights.entrySet()) {

            roll -= entry.getValue();

            if (roll < 0) {
                return entry.getKey();
            }
        }

        throw new IllegalStateException("Unable to pick a bill");
    }

    private List<Customer> generateCustomers() {

        var numberOfCustomers = RANDOM.nextInt(minCustomers, maxCustomers + 1);

        List<Customer> customers = new ArrayList<>();

        for (int i = 0; i < numberOfCustomers; i++) {

            customers.add(new Customer(pickBill()));
        }

        return customers;
    }

    private SimulationResult simulateDay() {

        var initialRegister = lemonadeStand.getRegister();
        var initialValue = lemonadeStand.calculateValue();

        var customers = generateCustomers();
        var totalCustomers = customers.size();

        var handledCustomers = 0;

        for (var customer : customers) {

            if (lemonadeStand.tryProcessPayment(customer.getBill())) handledCustomers++;
            else break;
        }

        var failedCustomers = totalCustomers - handledCustomers;

        return new SimulationResult(
            customers,
            handledCustomers,
            failedCustomers,
            initialRegister,
            lemonadeStand.getRegister(),
            lemonadeStand.emptyRegister(valueToLeaveIn),
            lemonadeStand.calculateValue()
        );
    }

    public List<SimulationResult> simulateDays() {
        
        List<SimulationResult> results = new ArrayList<>();

        for (int i = 0; i < simulationDays; i++) {

            results.add(simulateDay());
        }

        return results;
    }
}
