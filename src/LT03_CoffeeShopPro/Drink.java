package LT03_CoffeeShopPro;

public abstract class Drink implements IPromotion {
    public int id;
    public String name;
    public double price;

    public Drink()
    {};

    public Drink(int id, String name, double price)
    {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract void prepare();
    @Override
    public double applyDiscount(double percentage) {
        return this.price * ((100 - percentage) / 100);
    }
}
