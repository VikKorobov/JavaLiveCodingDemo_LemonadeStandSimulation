package Domain;

public enum Bill {
    
    FIVE_BUCKS(5),
    TEN_BUCKS(10),
    TWENTY_BUCKS(20),
    FIFTY_BUCKS(50);

    private final int VALUE;

    private Bill(int value){

        VALUE = value;
    }

    public int getValue() {

        return VALUE;
    }
}
