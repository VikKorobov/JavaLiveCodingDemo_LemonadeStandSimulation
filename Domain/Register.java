package Domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class Register {
    
    private HashMap<Bill, Integer> register;

    public Register(){

        register = new HashMap<>();
    }

    public boolean tryProcessPayment(int cost, Bill bill) {

        var requiredChange = bill.getValue() - cost;

        if (requiredChange < 0) return false;

        var registerClone = new HashMap<>(register);

        var billTypes = new ArrayList<>(registerClone.keySet());
        billTypes.sort(Comparator.comparingInt(Bill::getValue).reversed());

        for (var billType : billTypes) {

            if (requiredChange == 0) break;

            var availableBills = registerClone.get(billType);

            var billsToRemove = Math.min(
                availableBills,
                requiredChange / billType.getValue()
            );

            var remainingBills = availableBills - billsToRemove;

            requiredChange -= billsToRemove * billType.getValue();

            if (remainingBills == 0) {
                registerClone.remove(billType);
            } else {
                registerClone.put(billType, remainingBills);
            }
        }

        if (requiredChange > 0) return false;

        registerClone.merge(bill, 1, Integer::sum);
        register = registerClone;

        return true;
    }

    public int emptyRegister(int valueToLeaveIn) {

        if (valueToLeaveIn < 0) {

            throw new IllegalArgumentException(
                "Value to leave in cannot be negative"
            );
        }

        var billTypes = new ArrayList<>(register.keySet());
        billTypes.sort(Comparator.comparingInt(Bill::getValue).reversed());

        var currentValue = calculateValue();
        var valueRemoved = 0;

        for (var billType : billTypes) {

            if (currentValue <= valueToLeaveIn) break;

            var billsToRemove = Math.min(
                register.get(billType),
                Math.ceilDiv(currentValue - valueToLeaveIn, billType.getValue())
            );

            var removedValue = billsToRemove * billType.getValue();

            register.put(billType, register.get(billType) - billsToRemove);

            valueRemoved += removedValue;
            currentValue -= removedValue;
        }

        return valueRemoved;
    }

    public int calculateValue(){

        int totalValue = 0;

        for(var entry : register.entrySet()){

            totalValue += entry.getKey().getValue() * entry.getValue();
        }

        return totalValue;
    }

    public HashMap<Bill, Integer> getRegister(){

        return new HashMap<>(register);
    }
}
