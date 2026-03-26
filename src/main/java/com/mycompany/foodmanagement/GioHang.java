package com.mycompany.foodmanagement;

public class GioHang {
    private int maSanPham; // Vẫn cần mã để lát nữa trừ kho
    private String tenSanPham;
    private double giaBan;
    private String donVi;
    private int soLuong;
    private double thanhTien; // <-- Bổ sung Thành Tiền

    public GioHang(int maSanPham, String tenSanPham, double giaBan, String donVi, int soLuong) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaBan = giaBan;
        this.donVi = donVi;
        this.soLuong = soLuong;
        this.thanhTien = giaBan * soLuong; // Tự động tính toán khi tạo mới
    }

    // Các hàm Getter để đổ dữ liệu lên bảng
    public int getMaSanPham() { return maSanPham; }
    public String getTenSanPham() { return tenSanPham; }
    public double getGiaBan() { return giaBan; }
    public String getDonVi() { return donVi; }
    public int getSoLuong() { return soLuong; }
    public double getThanhTien() { return thanhTien; } // Getter cho Thành tiền
    
    // Setter dùng để cộng dồn số lượng nếu khách chọn thêm món đã có trong giỏ
    public void setSoLuong(int soLuong) { 
        this.soLuong = soLuong; 
        this.thanhTien = this.giaBan * this.soLuong;
    }
}