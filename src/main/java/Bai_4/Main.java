/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_4;

import Bai_1.SinhVien;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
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

        // Đọc dữ liệu từ file sinhvien.txt
        try (BufferedReader br = new BufferedReader(new FileReader("sinhvien.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String maSV = parts[0];
                    String hoTen = parts[1];
                    double diemTB = Double.parseDouble(parts[2]);
                    danhSach.add(new SinhVien(maSV, hoTen, diemTB));
                }
            }
        } catch (IOException e) {
            System.out.println("Loi đọc file: " + e.getMessage());
        }

        // Sắp xếp theo điểm trung bình giảm dần
        danhSach.sort((sv1, sv2) -> Double.compare(sv2.getDiemTB(), sv1.getDiemTB()));

        // Ghi danh sách đã sắp xếp vào file sinhvien_sorted.txt
        try (FileWriter fw = new FileWriter("sinhvien_sorted.txt")) {
            for (SinhVien sv : danhSach) {
                fw.write(sv.toString() + "\n");
            }
            System.out.println("Da ghi danh sach da sap xep vao file sinhvien_sorted.txt");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }    
}
