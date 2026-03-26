package com.mycompany.foodmanagement;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PhieuNhapController {

    // Khai báo các Label thông tin
    @FXML private Label pn_lbl_maNCC;
    @FXML private Label pn_lbl_tenNCC; // Cái Label chữ to ở giữa
    @FXML private Label pn_lbl_tongTien;
    
    // Khai báo Bảng và Cột
    @FXML private TableView<GioHangNhap> pn_tableView;
    @FXML private TableColumn<GioHangNhap, String> pn_col_tenSP;
    @FXML private TableColumn<GioHangNhap, String> pn_col_donVi;
    @FXML private TableColumn<GioHangNhap, Double> pn_col_giaNhap;
    @FXML private TableColumn<GioHangNhap, Integer> pn_col_soLuong;
    @FXML private TableColumn<GioHangNhap, Double> pn_col_thanhTien;

    // Hàm này sẽ được MainForm gọi để ném dữ liệu Nhập Kho sang
    public void setDuLieuPhieuNhap(ObservableList<GioHangNhap> danhSachNhap, int maNCC, String tenNCC, double tongTien) {
        
        // 1. Điền thông tin text lên các Label
        pn_lbl_maNCC.setText("Mã Nhà Cung Cấp: NCC" + String.format("%03d", maNCC));
        if(pn_lbl_tenNCC != null) {
            pn_lbl_tenNCC.setText(tenNCC); 
        }
        pn_lbl_tongTien.setText("Tổng Tiền Nhập: " + String.format("%,.0f", tongTien) + " VNĐ");

        // 2. Móc nối các cột với object GioHangNhap
        pn_col_tenSP.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        pn_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        pn_col_giaNhap.setCellValueFactory(new PropertyValueFactory<>("giaNhap"));
        pn_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuong"));
        pn_col_thanhTien.setCellValueFactory(new PropertyValueFactory<>("thanhTien"));

        // 3. Đổ dữ liệu món hàng vào bảng
        pn_tableView.setItems(danhSachNhap);
    }
    
}