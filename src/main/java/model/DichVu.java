/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 *
 * @author ADMIN
 */
class DichVu {

    public class KhachHang {

        private int maKhachHang;
        private String hoTen;
        private String diaChi;
        private String soDienThoai;

        public KhachHang(int maKhachHang, String hoTen, String diaChi, String soDienThoai) {
            this.maKhachHang = maKhachHang;
            this.hoTen = hoTen;
            this.diaChi = diaChi;
            this.soDienThoai = soDienThoai;
        }

        public KhachHang() {
        }

        public int getMaKhachHang() {
            return maKhachHang;
        }

        public void setMaKhachHang(int maKhachHang) {
            this.maKhachHang = maKhachHang;
        }

        public String getHoTen() {
            return hoTen;
        }

        public void setHoTen(String hoTen) {
            this.hoTen = hoTen;
        }

        public String getDiaChi() {
            return diaChi;
        }

        public void setDiaChi(String diaChi) {
            this.diaChi = diaChi;
        }

        public String getSoDienThoai() {
            return soDienThoai;
        }

        public void setSoDienThoai(String soDienThoai) {
            this.soDienThoai = soDienThoai;
        }

        @Override
        public String toString() {
            return "KhachHang{" + "maKhachHang=" + maKhachHang + ", hoTen=" + hoTen + ", diaChi=" + diaChi + ", soDienThoai=" + soDienThoai + '}';
        }
    }
}
