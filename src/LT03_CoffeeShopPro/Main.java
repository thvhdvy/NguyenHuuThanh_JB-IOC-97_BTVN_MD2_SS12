package LT03_CoffeeShopPro;

import LT02_TechAsset.Asset;
import LT02_TechAsset.Computer;
import LT02_TechAsset.NetworkDevice;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Drink[] drinks = new Drink[50];
        int sl = 0;

        boolean flag = true;
        while (flag) {
            mainMenu();
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                // 1. Them mon vao menu
                case 1:
                    System.out.print("1. Coffee\n2. Fruit Tea\nKieu thuc uong: ");
                    int kieu;
                    do {
                        kieu = Integer.parseInt(sc.nextLine());
                    } while (kieu != 1 && kieu != 2);
                    System.out.print("Id: ");
                    int new_id = Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    String new_name = sc.nextLine();
                    System.out.println("Price: ");
                    double new_price = Double.parseDouble(sc.nextLine());
                    if (kieu == 1) // coffee
                    {
                        Drink new_drink = new Coffee(new_id, new_name, new_price);
                        drinks[sl] = new_drink;
                    }
                    else if (kieu == 2) // Fruit Tea
                    {
                        Drink new_drink = new FruitTea(new_id, new_name, new_price);
                        drinks[sl] = new_drink;
                    }
                    sl++;
                    break;
                // 2. In menu
                case 2:
                    inMenu(drinks, sl);
                    break;
                // 3. in menu ap dung ma giam gia
                case 3:
                    inMenuGiamGia(drinks, sl);
                    break;
                // 4. Xoa mon khoi menu
                case 4:
                    System.out.print("Nhap id mon can xoa: ");
                    int del_id = Integer.parseInt(sc.nextLine());
                    if(!timMonBangId(del_id, drinks, sl))
                    {
                        System.out.println("Khong tim thay mon");
                    }
                    else
                    {
                        xoaMonBangId(del_id, drinks, sl);
                        sl--;
                    }
                    break;
                // 5. Thong ke tinh trung binh cac mon trong menu
                case 5:
                    System.out.print("Trung binh gia cac mon trong menu: ");
                    inGiaTrungBinh(drinks, sl);
                    break;
                // 6. Thoat
                case 6:
                    System.out.println("Thoat chuong trinh");
                    flag = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        }
    }

    public static void mainMenu() {
        System.out.println("============ LT03_CoffeeShopPro ============");
        System.out.println("1. Them mon vao menu");
        System.out.println("2. Hien thi menu");
        System.out.println("3. Ap dung ma giam gia");
        System.out.println("4. Xoa mon");
        System.out.println("5. Thong ke");
        System.out.println("6. Thoat");
        System.out.print("Lua chon: ");
    }

    public static void inMenu(Drink[] drinks, int sl) {
        for (int i = 0; i < sl; i++) {
            System.out.println("Name: " + drinks[i].name +"\nPrepare: ");
            drinks[i].prepare();
        }
    }

    public static void inMenuGiamGia(Drink[] drinks, int sl) {
        for (int i = 0; i < sl; i++) {
            System.out.println("Sau giam gia 50%: " + drinks[i].applyDiscount(50));
        }
    }

    public static boolean timMonBangId(int id,  Drink[] drinks, int sl) {
        for (int i = 0; i < sl; i++) {
            if (drinks[i].id == id) {
                return true;
            }
        }
        return false;
    }

    public static void xoaMonBangId(int id,  Drink[] drinks, int sl) {
        // dang co 2 mon trong menu
        int del_index = -1;
        for (int i = 0; i < sl; i++) {
            if (drinks[i].id == id) {
                del_index = i;
            }
        }
        System.out.println("index moi lay: " + del_index); // = 0
        System.out.println("sl: " + sl);                   // = 2
        if (del_index != -1) { //
            Drink[] new_drinks = new Drink[sl-1]; // mang moi [1]
            int j = 0;
            for (int i = 0; i < sl; i++) {
                System.out.println(i);
                if(i == del_index) continue;
                new_drinks[j] = drinks[i];
                j++;
            }
            System.out.println("Da qua gan mang moi");
            for (int i = 0; i < sl-1; i++) {
                drinks[i] = new_drinks[i];
            }
        }
    }

    public static void inGiaTrungBinh(Drink[] drinks, int sl) {
        double sum = 0;
        for (int i = 0; i < sl; i++) {
            sum += drinks[i].price;
        }
        System.out.println(sum/sl);
    }

}
