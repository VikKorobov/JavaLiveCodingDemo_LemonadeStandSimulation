package Simulation;

import java.util.Map;
import Domain.Bill;

public record BillWeights(Map<Bill, Double> billWeights) {

    private static final double EPSILON = 1e-9;

    public BillWeights {

        if (billWeights == null || billWeights.isEmpty()) {
            
            throw new IllegalArgumentException(
                "Bill weights should not be empty"
            );
        }

        billWeights = Map.copyOf(billWeights);

        double totalWeight = 0;

        for (double weight : billWeights.values()) {

            if (!Double.isFinite(weight) || weight < 0 || weight > 1) {
                
                throw new IllegalArgumentException(
                    "Each bill weight must be between 0 and 1"
                );
            }

            totalWeight += weight;
        }

        if (Math.abs(totalWeight - 1.0) > EPSILON) {

            throw new IllegalArgumentException("Bill weights should add up to 1");
        }
    }
}