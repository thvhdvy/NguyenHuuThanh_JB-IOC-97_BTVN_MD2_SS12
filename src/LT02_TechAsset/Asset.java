package LT02_TechAsset;

public abstract class Asset {
    public String asserCode;
    public String name;
    public double purchasePrice;

    public Asset() {
    }

    public Asset(String asserCode, String name, double purchasePrice) {
        this.asserCode = asserCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public abstract void getMarketValue();
    public abstract void showValue(Asset a);

    public void displayData()
    {
        System.out.println("Asset Code: "  + this.asserCode);
        System.out.println("Name: " + name);
        System.out.println("Purchase Price: " + purchasePrice);
    }

}
