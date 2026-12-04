package Simulation;

import java.util.Map;
import java.util.StringJoiner;
import java.util.List;

import Domain.Bill;
import Domain.Customer;

public record SimulationResult(
    List<Customer> customers,
    int handledCustomers,
    int failedCustomers,
    Map<Bill, Integer> registerStartState,
    Map<Bill, Integer> registerEndState,
    int valueRemoved,
    int valueLeft
) {
    public SimulationResult {

        if (handledCustomers < 0 || failedCustomers < 0) {

            throw new IllegalArgumentException(
                "Customer counts cannot be negative"
            );
        }

        registerStartState = Map.copyOf(registerStartState);
        registerEndState = Map.copyOf(registerEndState);
    }

    public int totalCustomers() {

        return Math.addExact(handledCustomers, failedCustomers);
    }

    //NOTE: This is fancy. It's called run-length encoding (RLE) and I looked this up.
    public String customerQueuePreview() {

        var preview = new StringJoiner(", ", "{", "}");

        Bill previousBill = null;
        int count = 0;

        for (var customer : customers) {

            var bill = customer.getBill();

            if (bill == previousBill) {

                count++;
                continue;
            }

            if (count > 0) preview.add(count + "x " + previousBill);
            
            previousBill = bill;
            count = 1;
        }

        if (count > 0) preview.add(count + "x " + previousBill);
        
        return preview.toString();
    }
}
