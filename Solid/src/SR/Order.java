package SR;

public class Order implements Save, Print {

    private String product;
    private int amount;

    public Order(String product, int amount) {
        this.product = product;
        this.amount = amount;
    }

    @Override
    public void printOrder(String print){
        System.out.println(print);
    }

    @Override
    public void saveDataBase(){
        System.out.println("saved");
    }
}
