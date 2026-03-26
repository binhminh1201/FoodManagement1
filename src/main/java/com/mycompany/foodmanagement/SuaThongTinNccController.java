package com.mycompany.foodmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SuaThongTinNccController {

    @FXML private TextField txt_tenNCC;
    @FXML private TextField txt_sdt;
    @FXML private TextField txt_diaChi;
    @FXML private Button btn_luu;
    @FXML private Button btn_huy;

    private boolean isEditMode = false; // Biến cờ: False là Thêm mới, True là Sửa
    private int maNccDangSua = -1;

    // Hàm này được MainForm gọi nếu người dùng chọn chế độ Sửa
    public void setEditMode(NhaCungCap ncc) {
        isEditMode = true;
        maNccDangSua = ncc.getMaNCC();
        
        // Đổ dữ liệu cũ lên ô nhập để sửa
        txt_tenNCC.setText(ncc.getTenNCC());
        txt_sdt.setText(ncc.getSoDienThoai());
        txt_diaChi.setText(ncc.getDiaChi());
    }

    @FXML
    public void luuThongTin() {
        String ten = txt_tenNCC.getText().trim();
        String sdt = txt_sdt.getText().trim();
        String diaChi = txt_diaChi.getText().trim();

        if (ten.isEmpty() || sdt.isEmpty() || diaChi.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Vui lòng điền đầy đủ thông tin Nhà Cung Cấp!");
            alert.showAndWait();
            return;
        }

        Connection connect = Database.connectDb();
        try {
            // 1. Lấy mã người dùng thực tế đang đăng nhập (Giống hệt bên Xuất Hóa Đơn)
            int maNguoiDung = -1;
            String sqlUser = "SELECT ma_nguoi_dung FROM NGUOI_DUNG WHERE ten_dang_nhap = ?";
            PreparedStatement prepUser = connect.prepareStatement(sqlUser);
            prepUser.setString(1, Data.username);
            ResultSet rsUser = prepUser.executeQuery();
            if (rsUser.next()) {
                maNguoiDung = rsUser.getInt("ma_nguoi_dung");
            } else {
                return; // Lỗi không tìm thấy user
            }

            // 2. Chạy lệnh SQL tùy theo chế độ Thêm hay Sửa
            if (isEditMode) {
                String sqlUpdate = "UPDATE NHA_CUNG_CAP SET ten_nha_cung_cap = ?, so_dien_thoai = ?, dia_chi = ? WHERE ma_nha_cung_cap = ?";
                PreparedStatement prep = connect.prepareStatement(sqlUpdate);
                prep.setNString(1, ten);
                prep.setString(2, sdt);
                prep.setNString(3, diaChi);
                prep.setInt(4, maNccDangSua);
                prep.executeUpdate();
            } else {
                String sqlInsert = "INSERT INTO NHA_CUNG_CAP (ten_nha_cung_cap, so_dien_thoai, dia_chi, ma_nguoi_dung) VALUES (?, ?, ?, ?)";
                PreparedStatement prep = connect.prepareStatement(sqlInsert);
                prep.setNString(1, ten);
                prep.setString(2, sdt);
                prep.setNString(3, diaChi);
                prep.setInt(4, maNguoiDung);
                prep.executeUpdate();
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(isEditMode ? "Đã cập nhật thông tin thành công!" : "Đã thêm Nhà Cung Cấp mới thành công!");
            alert.showAndWait();

            // Sửa xong thì đóng popup lại
            dongCuaSo();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void dongCuaSo() {
        Stage stage = (Stage) btn_huy.getScene().getWindow();
        stage.close();
    }
}