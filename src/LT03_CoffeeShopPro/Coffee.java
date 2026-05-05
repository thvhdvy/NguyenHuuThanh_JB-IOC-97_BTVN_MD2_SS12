package LT03_CoffeeShopPro;

public class Coffee extends Drink{
    public Coffee(int id, String name, double price) {
        super(id, name, price);
    }

    public Coffee() {

    }

    @Override
    public void prepare() {
        System.out.println("Pha bang may");
    }
}
