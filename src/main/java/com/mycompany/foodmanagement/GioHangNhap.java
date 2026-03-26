package com.mycompany.foodmanagement;

public class GioHangNhap {
    private int maSanPham;
    private String tenSanPham;
    private double giaNhap; // Dùng Giá Nhập
    private String donVi;
    private int soLuong;

    public GioHangNhap(int maSanPham, String tenSanPham, double giaNhap, String donVi, int soLuong) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaNhap = giaNhap;
        this.donVi = donVi;
        this.soLuong = soLuong;
    }

    public int getMaSanPham() { return maSanPham; }
    public String getTenSanPham() { return tenSanPham; }
    public double getGiaNhap() { return giaNhap; }
    public String getDonVi() { return donVi; }
    public int getSoLuong() { return soLuong; }
    
    // Tự động tính Thành Tiền Nhập
    public double getThanhTien() { return this.soLuong * this.giaNhap; }

    // Dùng khi bị trùng món thì cộng dồn số lượng
    public void setSoLuong(int soLuongNhungMuaThem) {
        this.soLuong = soLuongNhungMuaThem;
    }
}