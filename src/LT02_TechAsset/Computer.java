package LT02_TechAsset;

public class Computer extends Asset {
    public int ram;
    public int cpu;
    public final double khauhao = 0.2;
    public Computer() {
    }

    public Computer(String asserCode, String name, double purchasePrice, int ram, int cpu) {
        super(asserCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public void getMarketValue()
    {
        System.out.println("Gia tri thi truong: ...");
    }

    @Override
    public void showValue(Asset a)
    {
        System.out.println("Gia tri hien tai: " + (this.purchasePrice + this.purchasePrice * this.khauhao));
    }

    @Override
    public void displayData()
    {
        super.displayData();
        System.out.println("RAM: " + this.ram);
        System.out.println("CPU: " + this.cpu);
    }
}
