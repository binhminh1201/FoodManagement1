package com.mycompany.foodmanagement;

import java.sql.Date;

public class SanPhamBayBan {
    private int maSanPham;
    private String tenSanPham;
    private String donVi;
    private double giaBanMacDinh;
    private int soLuongTrenQuay; // Kéo từ bảng TON_KHO (ma_kho = 2)
    private String trangThai; 
    private Date ngayTao;
    private String tenDanhMuc;
    private int maNguoiDung;
    private Date hanSuDung;

    public SanPhamBayBan(int maSanPham, String tenSanPham, String donVi, double giaBanMacDinh, 
                         int soLuongTrenQuay, String trangThai, Date ngayTao, String tenDanhMuc, int maNguoiDung , Date hanSuDung) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.donVi = donVi;
        this.giaBanMacDinh = giaBanMacDinh;
        this.soLuongTrenQuay = soLuongTrenQuay;
        this.trangThai = trangThai;
        this.ngayTao = ngayTao;
        this.tenDanhMuc = tenDanhMuc;
        this.maNguoiDung = maNguoiDung;
        this.hanSuDung = hanSuDung;
    }

    // Các hàm Getters để đổ lên cột
    public String getMaSanPhamHienThi() { return "SP" + maSanPham; }
    public int getMaSanPham() { return maSanPham; }
    public String getTenSanPham() { return tenSanPham; }
    public String getDonVi() { return donVi; }
    public double getGiaBanMacDinh() { return giaBanMacDinh; }
    public int getSoLuongTrenQuay() { return soLuongTrenQuay; }
    public String getTrangThai() { return trangThai; }
    public Date getNgayTao() { return ngayTao; }
    public String getTenDanhMuc() { return tenDanhMuc; }
    public int getMaNguoiDung() { return maNguoiDung; }
    public Date getHanSuDung() { return hanSuDung; }
}