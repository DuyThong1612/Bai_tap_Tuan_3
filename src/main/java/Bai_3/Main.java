/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_3;

import Bai_1.SinhVien;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
         System.out.println("Danh sach sinh vien co diem TB >= 8.0:");

        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String maSV = parts[0];
                    String hoTen = parts[1];
                    double diemTB = Double.parseDouble(parts[2]);

                    if (diemTB >= 8.0) {
                        SinhVien sv = new SinhVien(maSV, hoTen, diemTB);
                        System.out.println(sv);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Loi khi doc file: " + e.getMessage());
        }
    }
}
