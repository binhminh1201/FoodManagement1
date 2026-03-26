package com.mycompany.foodmanagement;

public class KhachHang { // Tên Class dùng PascalCase (Chữ K viết hoa)
    
    // Tên biến dùng camelCase (Chữ m, t, s viết thường)
    private int maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;

    // Constructor (Hàm khởi tạo)
    public KhachHang(int maKhachHang, String tenKhachHang, String soDienThoai) {
        this.maKhachHang = maKhachHang;
        this.tenKhachHang = tenKhachHang;
        this.soDienThoai = soDienThoai;
    }

    // Các hàm Getter (Tên hàm dùng camelCase)
    public int getMaKhachHang() {
        return maKhachHang;
    }

    public String getTenKhachHang() {
        return tenKhachHang;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }
}