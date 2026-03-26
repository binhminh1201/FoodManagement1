package com.mycompany.foodmanagement;

public class NhaCungCap {
    private int maNCC;
    private String tenNCC;
    private String soDienThoai;
    private String diaChi;
    private int maNguoiDung; // Người thêm NCC này

    public NhaCungCap(int maNCC, String tenNCC, String soDienThoai, String diaChi, int maNguoiDung) {
        this.maNCC = maNCC;
        this.tenNCC = tenNCC;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.maNguoiDung = maNguoiDung;
    }

    // Các hàm Getter
    public int getMaNCC() { return maNCC; }
    public String getTenNCC() { return tenNCC; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getDiaChi() { return diaChi; }
    public int getMaNguoiDung() { return maNguoiDung; }
}