/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_1;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<SinhVien> danhSach = new ArrayList<>();

        System.out.print("Nhap so luong sinh vien: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin sinh vien thu " + (i + 1) + ":");

            System.out.print("Ma so sinh vien: ");
            String maSV = scanner.nextLine();

            System.out.print("Ho Ten: ");
            String hoTen = scanner.nextLine();

            System.out.print("Diem trung binh: ");
            double diemTB = Double.parseDouble(scanner.nextLine());

            SinhVien sv = new SinhVien(maSV, hoTen, diemTB);
            danhSach.add(sv);
        }

        // Ghi vào file
        try (FileWriter writer = new FileWriter("sinhvien.txt")) {
            for (SinhVien sv : danhSach) {
                writer.write(sv.toString() + "\n");
            }
            System.out.println("Da ghi danh sach sinh vien vao file sinhvien.txt");
        } catch (IOException e) {
            System.out.println("Loi khi ghi file: " + e.getMessage());
        }

        scanner.close();
    }
}
