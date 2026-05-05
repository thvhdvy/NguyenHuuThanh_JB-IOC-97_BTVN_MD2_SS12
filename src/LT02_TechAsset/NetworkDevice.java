package LT02_TechAsset;

public class NetworkDevice extends Asset{
    public int numberOfPorts;
    public final double khauhao = 0.1;

    public NetworkDevice() {

    }

    public NetworkDevice(String asserCode, String name, double purchasePrice, int numberOfPorts) {
        super(asserCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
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
        System.out.println("Number of Ports: " + this.numberOfPorts);
    }
}
