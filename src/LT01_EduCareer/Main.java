package LT01_EduCareer;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Staff[] lst = new Staff[100];
        int sl = 0;
        boolean flag = true;
        while (flag) {
            mainMenu();
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                // 1. Them nhan vien
                case 1:
                    System.out.println("1. Giang vien\n2. Nhan vien hanh chinh\nKieu nhan vien: ");
                    int kieunv;
                    do {
                        kieunv = Integer.parseInt(sc.nextLine());
                    } while (kieunv != 1 && kieunv != 2);
                    if (kieunv == 1) // giang vien
                    {
                        System.out.print("Nhap id: ");
                        int new_id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhap ten: ");
                        String new_name = sc.nextLine();
                        System.out.println("Nhap baseSalary: ");
                        double new_baseSalary = Double.parseDouble(sc.nextLine());
                        System.out.println("Nhap gio day: ");
                        int new_teachingHours = Integer.parseInt(sc.nextLine());
                        Staff new_lecturer = new Lecturer(new_id, new_name, new_baseSalary, new_teachingHours);
                        lst[sl] = new_lecturer;
                        sl++;
                    }
                    else if (kieunv == 2)
                    {
                        System.out.print("Nhap id: ");
                        int new_id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhap ten: ");
                        String new_name = sc.nextLine();
                        System.out.print("Nhap baseSalary: ");
                        double new_baseSalary = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhap bonus: ");
                        double new_bonus = Double.parseDouble(sc.nextLine());
                        Staff new_adminStaff = new AdminStaff(new_id, new_name, new_baseSalary, new_bonus);
                        lst[sl] = new_adminStaff;
                        sl++;
                    }
                    break;
                // 2. In ds nhan vien
                case 2:
                    inDSNhanVien(lst, sl);
                    break;
                // 3. Cap nhat thong tin nhan vien
                case 3:
                    System.out.print("Nhap id: ");
                    int upd_id = Integer.parseInt(sc.nextLine());
                    int upd_index = findStaffByID(upd_id, lst, sl);
                    if (upd_index != -1)
                    {
                        if(lst[upd_index] instanceof Lecturer) {
                            System.out.print("Nhap ten: ");
                            String new_name = sc.nextLine();
                            System.out.println("Nhap baseSalary: ");
                            double new_baseSalary = Double.parseDouble(sc.nextLine());
                            System.out.println("Nhap gio day: ");
                            int new_teachingHours = Integer.parseInt(sc.nextLine());
                            lst[upd_index] = new Lecturer(upd_id, new_name, new_baseSalary, new_teachingHours);
                        }
                        else if (lst[upd_index] instanceof AdminStaff)
                        {
                            System.out.print("Nhap ten: ");
                            String new_name = sc.nextLine();
                            System.out.println("Nhap baseSalary: ");
                            double new_baseSalary = Double.parseDouble(sc.nextLine());
                            System.out.println("Nhap bonus: ");
                            double new_bonus = Double.parseDouble(sc.nextLine());
                            lst[upd_index] = new AdminStaff(upd_id, new_name, new_baseSalary, new_bonus);
                        }
                    }
                    else
                    {
                        System.out.println("Khong tim thay nhan vien");
                    }
                    break;
                // 4. Xoa nhan vien
                case 4:
                    System.out.print("Nhap id: ");
                    int del_id = Integer.parseInt(sc.nextLine());
                    int del_index = findStaffByID(del_id, lst, sl);
                    if (del_index != -1)
                    {
                        deleteStaffByIndex(del_index, lst, sl);
                        sl--;
                    }
                    else
                    {
                        System.out.println("Khong tim thay nhan vien");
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
        System.out.println("=============== Welcome to LT01_EduCareer =============");
        System.out.println("1. Them nhan vien");
        System.out.println("2. Hien thi danh sach nhan vien");
        System.out.println("3. Cap nhat thong tin nhan vien");
        System.out.println("4. Xoa nhan vien");
        System.out.println("5. Thoat");
        System.out.print("Lua chon cua ban: ");
    }
    // in ds nhan vien
    public static void inDSNhanVien(Staff[] lst, int sl)
    {
        for(int i = 0; i < sl; i++)
        {
            lst[i].displayData();
        }
    }
    // tim nhan vien theo ID
    public static int findStaffByID(int id, Staff[] lst, int sl)
    {
        for (int i = 0; i < sl; i++)
        {
            if(lst[i].id == id)
                return i;
        }
        return -1;
    }
    // xoa nhan vien bang index
    public static void deleteStaffByIndex(int index, Staff[] lst, int sl)
    {
        Staff[] new_lst = new Staff[sl-1];
        for(int i = 0; i < sl; i++)
        {
            if(i == index) continue;
            new_lst[i] = lst[i];
        }
        for (int i = 0; i < new_lst.length; i++)
        {
            lst[i] = new_lst[i];
        }
    }
}
