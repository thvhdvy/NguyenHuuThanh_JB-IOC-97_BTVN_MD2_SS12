package LT02_TechAsset;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Asset[] lst = new Asset[100];
        int sl = 0;
        boolean flag = true;
        while (flag) {
            mainMenu();
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                // 1. Them nhan vien
                case 1:
                    System.out.print("1. Computer\n2. Network Device\nKieu thiet bi: ");
                    int kieu;
                    do {
                        kieu = Integer.parseInt(sc.nextLine());
                    } while (kieu != 1 && kieu != 2);
                    if (kieu == 1) // computer
                    {
                        System.out.print("Asset Code: ");
                        String new_assetCode = sc.nextLine();
                        System.out.print("Name: ");
                        String new_name = sc.nextLine();
                        System.out.println("Purchase Price: ");
                        double new_purchasePrice = Double.parseDouble(sc.nextLine());
                        System.out.println("RAM: ");
                        int new_ram = Integer.parseInt(sc.nextLine());
                        System.out.println("CPU: ");
                        int new_cpu = Integer.parseInt(sc.nextLine());
                        Asset new_asset = new Computer(new_assetCode, new_name, new_purchasePrice, new_ram, new_cpu);
                        lst[sl] = new_asset;
                        sl++;
                    }
                    else if (kieu == 2) // Network Device
                    {
                        System.out.print("Asset Code: ");
                        String new_assetCode = sc.nextLine();
                        System.out.print("Name: ");
                        String new_name = sc.nextLine();
                        System.out.println("Purchase Price: ");
                        double new_purchasePrice = Double.parseDouble(sc.nextLine());
                        System.out.println("Number of Ports: ");
                        int new_ports = Integer.parseInt(sc.nextLine());
                        Asset new_asset = new NetworkDevice(new_assetCode, new_name, new_purchasePrice, new_ports);
                        lst[sl] = new_asset;
                        sl++;
                    }
                    break;
                // 2. In ds thiet bi
                case 2:
                    inDSThietBi(lst, sl);
                    break;
                // 3. Tim thiet bi
                case 3:
                    System.out.print("1. Theo Asset Code\n2. Theo Purchase Price\nKieu tim kiem: ");
                    int kieu_tim;
                    do {
                        kieu_tim = Integer.parseInt(sc.nextLine());
                    } while (kieu_tim != 1 && kieu_tim != 2);
                    if (kieu_tim == 1)
                    {
                        System.out.print("Asset Code: ");
                        String find_assetCode = sc.nextLine();
                        int asset_index = findAssetByCode(find_assetCode, lst, sl);
                        if (asset_index != -1)
                        {
                            lst[asset_index].displayData();
                        }
                        else
                        {
                            System.out.println("Khong tim thay thiet bi");
                        }
                    }
                    else
                    {
                        System.out.print("Purchase Prices: ");
                        double find_purchasePrice = Double.parseDouble(sc.nextLine());
                        findAssetByPurchasePrice(find_purchasePrice, lst, sl);
                    }

                    break;
                // 4. Cap nhat gia goc
                case 4:
                    System.out.print("Asset Code: ");
                    String find_assetCode = sc.nextLine();
                    int upd_index = findAssetByCode(find_assetCode, lst, sl);
                    if (upd_index != -1)
                    {
                        System.out.print("Nhap gia goc moi: ");
                        lst[upd_index].purchasePrice = Double.parseDouble(sc.nextLine());
                    }
                    break;
                // 5. thoat
                case 5:
                    System.out.println("Thoat chuong trinh...");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }


    }

    // main menu
    public static void mainMenu()
    {
        System.out.println("=============== Welcome to LT02 Tech Asset =============");
        System.out.println("1. Them tai san");
        System.out.println("2. Hien thi danh sach tai san");
        System.out.println("3. Tim kiem tai san theo assetCode hoac purchasePrice");
        System.out.println("4. Sua gia goc tai san");
        System.out.println("5. Thoat");
        System.out.print("Lua chon cua ban: ");
    }
    // in ds nhan vien
    public static void inDSThietBi(Asset[] lst, int sl)
    {
        for(int i = 0; i < sl; i++)
        {
            lst[i].displayData();
        }
    }
    // tim nhan vien theo ID
    public static int findAssetByCode(String find_assetCode, Asset[] lst, int sl)
    {
        for (int i = 0; i < sl; i++)
        {
            if(lst[i].asserCode.equals(find_assetCode))
                return i;
        }
        return -1;
    }
    // tim ds thiet bi > purchase price
    public static void findAssetByPurchasePrice(double find_purchasePrice, Asset[] lst, int sl)
    {
        for(int i = 0; i < sl; i++)
        {
            if(lst[i].purchasePrice >= find_purchasePrice)
            {
                lst[i].displayData();
            }
        }
    }

}
