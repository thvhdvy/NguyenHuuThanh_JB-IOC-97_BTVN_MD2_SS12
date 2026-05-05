package LT03_CoffeeShopPro;

public class FruitTea extends Drink {

    public FruitTea() {
    }

    public FruitTea(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lac voi da va trai cay tuoi");
    }

}
