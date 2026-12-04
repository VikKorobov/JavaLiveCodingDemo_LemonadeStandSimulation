package Domain;

public class Customer {
    
    private final Bill bill;

    public Customer(Bill bill){

        this.bill = bill;
    }

    public Bill getBill(){

        return bill;
    }
}
