import java.util.HashMap;
import Domain.Bill;
import Domain.LemonadeStand;
import Domain.Register;
import Simulation.BillWeights;
import Statistics.SimulationAnalyer;

public class App {

    private static final int MIN_CUSTOMERS = 3;
    private static final int MAX_CUSTOMERS = 15;
    private static final int SIMULATION_DAYS = 30;
    private static final int LEMONADE_PRICE = 5;
    private static final int VALUE_TO_LEAVE_IN = 50;
    private static final HashMap<Bill, Double> BILL_WEIGHTS = new HashMap<>();
    private static Long seed = null;


    static {
        BILL_WEIGHTS.put(Bill.FIVE_BUCKS, 0.7);
        BILL_WEIGHTS.put(Bill.TEN_BUCKS, 0.2);
        BILL_WEIGHTS.put(Bill.TWENTY_BUCKS, 0.07);
        BILL_WEIGHTS.put(Bill.FIFTY_BUCKS, 0.03);

        if (seed == null) seed = System.currentTimeMillis();
        System.out.println("Current Seed: " + seed);
    }
    public static void main(String[] args) {
        
        var billWeights = new BillWeights(BILL_WEIGHTS);
        var lemonadeStand = new LemonadeStand(new Register(), LEMONADE_PRICE);

        var simulation = new Simulation.Simulation(
            lemonadeStand,
            MIN_CUSTOMERS,
            MAX_CUSTOMERS,
            SIMULATION_DAYS,
            billWeights,
            VALUE_TO_LEAVE_IN,
            seed
        );

        var results = simulation.simulateDays();
        var analyzer = new SimulationAnalyer(results);
        analyzer.analyze();

    }
}
