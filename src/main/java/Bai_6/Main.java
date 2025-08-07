/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_6;

import Bai_5.NhanVien;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Main {
     public static void main(String[] args) {
        List<NhanVien> danhSach;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("nhanvien.dat"))) {
            // Đọc đối tượng từ file và ép kiểu về List NhanVien
            danhSach = (List<NhanVien>) ois.readObject();

            // In danh sách nhân viên
            System.out.println("Danh sách nhân viên đọc từ file:");
            for (NhanVien nv : danhSach) {
                System.out.println(nv);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }
}
