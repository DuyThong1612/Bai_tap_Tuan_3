/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_2;

import Bai_1.SinhVien;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
         List<SinhVien> danhSach = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Tách chuỗi thành các phần: maSV;hoTen;diemTB
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String maSV = parts[0];
                    String hoTen = parts[1];
                    double diemTB = Double.parseDouble(parts[2]);

                    SinhVien sv = new SinhVien(maSV, hoTen, diemTB);
                    danhSach.add(sv);
                }
            }
        } catch (IOException e) {
            System.out.println("Loi đoc file: " + e.getMessage());
        }

        // In danh sách sinh viên
        System.out.println("Danh sach sinh vien đoc tu file:");
        for (SinhVien sv : danhSach) {
            System.out.println(sv);
        }
    }
}
