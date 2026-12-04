package Domain;

import java.util.HashMap;

public class LemonadeStand{
    
    private final Register register;
    private final int lemonadeCost;

    public LemonadeStand(Register register, int lemonadeCost){

        this.register = register;
        this.lemonadeCost = lemonadeCost;
    }

    public boolean tryProcessPayment(Bill bill){

        return register.tryProcessPayment(lemonadeCost, bill);
    }

    public HashMap<Bill, Integer> getRegister(){

        return register.getRegister();
    }

    public int getLemonadeCost(){

        return lemonadeCost;
    }

    public int emptyRegister(int valueToLeaveIn){

        return register.emptyRegister(valueToLeaveIn);
    }

    public int calculateValue(){

        return register.calculateValue();
    }
}