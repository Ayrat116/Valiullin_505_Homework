package DI;

public class Store {
    private Transaction transaction;


    public Store(Transaction transaction){
        this.transaction = transaction;
    }

    public void toPay (int amount){
        transaction.doTransaction(amount);
    }


}