package com.mycompany.foodmanagement;

import java.sql.Date;

public class SanPhamTonKho {
    private int maSanPham;
    private String tenSanPham;
    private String donVi;
    private double giaNhapMacDinh; // <-- Thêm mới
    private double giaBanMacDinh;
    private int soLuongTon;        // Số lượng trong Kho Tổng
    private int maDanhMuc;         // <-- Thêm Mã Danh Mục
    private String tenDanhMuc;
    private int maNguoiDung;
    private Date ngayTao;
    private Date hanSuDung;

    public SanPhamTonKho(int maSanPham, String tenSanPham, String donVi, double giaNhapMacDinh, double giaBanMacDinh, 
                         int soLuongTon, int maDanhMuc, String tenDanhMuc, int maNguoiDung, Date ngayTao, Date hanSuDung) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.donVi = donVi;
        this.giaNhapMacDinh = giaNhapMacDinh;
        this.giaBanMacDinh = giaBanMacDinh;
        this.soLuongTon = soLuongTon;
        this.maDanhMuc = maDanhMuc;
        this.tenDanhMuc = tenDanhMuc;
        this.maNguoiDung = maNguoiDung;
        this.ngayTao = ngayTao;
        this.hanSuDung = hanSuDung;
    }

    // Các hàm Getter BẮT BUỘC PHẢI CÓ
    public String getMaSanPhamHienThi() { return "SP" + maSanPham; }
    public int getMaSanPham() { return maSanPham; }
    public String getTenSanPham() { return tenSanPham; }
    public String getDonVi() { return donVi; }
    public double getGiaNhapMacDinh() { return giaNhapMacDinh; }
    public double getGiaBanMacDinh() { return giaBanMacDinh; }
    public int getSoLuongTon() { return soLuongTon; }
    public int getMaDanhMuc() { return maDanhMuc; }
    public String getTenDanhMuc() { return tenDanhMuc; }
    public int getMaNguoiDung() { return maNguoiDung; }
    public Date getNgayTao() { return ngayTao; }
    public Date getHanSuDung() { return hanSuDung; }
}