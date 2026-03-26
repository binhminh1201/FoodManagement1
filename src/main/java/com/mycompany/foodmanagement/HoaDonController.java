package com.mycompany.foodmanagement;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class HoaDonController {

    // Khai báo các thành phần giao diện đã đặt fx:id trong Scene Builder
    @FXML private Label hd_lbl_maKhachHang;
    @FXML private Label hd_lbl_tongTien;
    
    @FXML private TableView<GioHang> hd_tableView;
    @FXML private TableColumn<GioHang, String> hd_col_tenSP;
    @FXML private TableColumn<GioHang, String> hd_col_donVi;
    @FXML private TableColumn<GioHang, Integer> hd_col_soLuong;
    @FXML private TableColumn<GioHang, Double> hd_col_giaBan;
    @FXML private TableColumn<GioHang, Double> hd_col_thanhTien;

    // HÀM NÀY SẼ ĐƯỢC GỌI TỪ MÀN HÌNH CHÍNH ĐỂ BẮN DỮ LIỆU SANG
    public void setDuLieuHoaDon(ObservableList<GioHang> danhSachMua, int maKH, double tongTien) {
        
        // 1. In Mã Khách Hàng và Tổng Tiền
        hd_lbl_maKhachHang.setText("Mã Khách Hàng: KH" + String.format("%03d", maKH));
        hd_lbl_tongTien.setText("Tổng Thanh Toán: " + tongTien + " VNĐ");

        // 2. Móc nối các cột với các thuộc tính của object GioHang
        hd_col_tenSP.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        hd_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        hd_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuong"));
        hd_col_giaBan.setCellValueFactory(new PropertyValueFactory<>("giaBan"));
        hd_col_thanhTien.setCellValueFactory(new PropertyValueFactory<>("thanhTien"));

        // 3. Đổ danh sách món ăn vào bảng Hóa Đơn
        hd_tableView.setItems(danhSachMua);
    }
}   