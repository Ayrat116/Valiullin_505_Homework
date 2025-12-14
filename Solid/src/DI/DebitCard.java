package DI;

public class DebitCard implements BankCard{

    @Override
    public void cardReturn() {

    }

    @Override
    public void doTransaction(int amount) {
        System.out.println("Оплата картой");
    }
}