/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai_5;

import java.io.Serializable;

/**
 *
 * @author ADMIN
 */
public class NhanVien implements Serializable {
    private String maSo;
    private String hoTen;
    private int tuoi;

    public NhanVien(String maSo, String hoTen, int tuoi) {
        this.maSo = maSo;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    @Override
    public String toString() {
        return "Ma so: " + maSo + ", Ho ten: " + hoTen + ", Tuoi: " + tuoi;
    }
}
