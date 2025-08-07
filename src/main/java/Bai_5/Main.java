/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_5;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<NhanVien> danhSach = new ArrayList<>();

        System.out.print("Nhap so luong nhan vien: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin nhan vien thu " + (i + 1) + ":");

            System.out.print("Ma so: ");
            String maSo = sc.nextLine();

            System.out.print("Ho Ten: ");
            String hoTen = sc.nextLine();

            System.out.print("Tuoi: ");
            int tuoi = Integer.parseInt(sc.nextLine());

            danhSach.add(new NhanVien(maSo, hoTen, tuoi));
        }

        // Ghi vào file nhị phân
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("nhanvien.dat"))) {
            oos.writeObject(danhSach);
            System.out.println("Da ghi danh sach nhan vien vao file nhanvien.dat");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }

        sc.close();
    }
}
