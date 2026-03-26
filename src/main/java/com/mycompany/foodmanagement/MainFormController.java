package com.mycompany.foodmanagement;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainFormController implements Initializable {
    
    // ==========================================
    // LÔ 1: BIẾN KẾT NỐI CƠ SỞ DỮ LIỆU
    // ==========================================
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;

    // ==========================================
    // LÔ 2: KHAI BÁO GIAO DIỆN (CHIA THEO TAB)
    // ==========================================
    
    // --- KHU VỰC MENU & CHUNG ---
    @FXML private Label username_label;
    @FXML private Label role_label;
    @FXML private Button btn_Thoat; 
    
    @FXML private Button btn_TrangChu; 
    @FXML private Button btn_KhachHang;
    @FXML private Button btn_SanPhamBayBan;
    @FXML private Button btn_TonKho;
    @FXML private Button btn_NhaCungCap;
    
    @FXML private AnchorPane form_TrangChu; 
    @FXML private AnchorPane form_KhachHang;
    @FXML private AnchorPane form_SanPhamBayBan;
    @FXML private AnchorPane form_TonKho;
    @FXML private AnchorPane form_NhaCungCap;

    // --- KHU VỰC TRANG CHỦ (DASHBOARD) ---
    @FXML private Label dashboard_tongKhachHang;
    @FXML private Label dashboard_tongHetHan;
    
    // --- KHU VỰC KHÁCH HÀNG / BÁN HÀNG (KH) ---
    
    // 1. Khai báo Bảng Hóa Đơn Tạm (Giỏ Hàng) ở góc phải
    @FXML private javafx.scene.control.TableView<GioHang> kh_tableView_gioHang;
    @FXML private javafx.scene.control.TableColumn<GioHang, String> kh_col_gioHang_tenSP;
    @FXML private javafx.scene.control.TableColumn<GioHang, Double> kh_col_gioHang_giaBan;
    @FXML private javafx.scene.control.TableColumn<GioHang, String> kh_col_gioHang_donVi;
    @FXML private javafx.scene.control.TableColumn<GioHang, Integer> kh_col_gioHang_soLuong;
    @FXML private javafx.scene.control.TableColumn<GioHang, Double> kh_col_gioHang_thanhTien;

    // 2. Khai báo danh sách lưu trữ giỏ hàng trong RAM (Chưa lưu xuống SQL vội)
    private ObservableList<GioHang> danhSachGioHang = FXCollections.observableArrayList();

    // 3. Các nút bấm tác vụ
    @FXML private javafx.scene.control.Button kh_btn_them; // Nút thêm vào hóa đơn tạm
    @FXML private javafx.scene.control.Button kh_btn_xoa;  // Nút xóa khỏi hóa đơn tạm
    @FXML private javafx.scene.control.Button kh_btn_xuatHoaDon;
    
    // --- KHU VỰC KHÁCH HÀNG: BẢNG SẢN PHẨM TRÊN QUẦY ---
    @FXML private javafx.scene.control.TableView<SanPhamBayBan> kh_tableView_sanPham;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> kh_col_maSanPham; 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> kh_col_tenSanPham;
        @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> kh_col_donVi;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Double> kh_col_giaBan;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> kh_col_trangThai; 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, java.sql.Date> kh_col_ngayTao;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> kh_col_tenDanhMuc;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Integer> kh_col_maNguoiDung;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Integer> kh_col_soLuong; 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, java.sql.Date> kh_col_hanSuDung; 
    // Các ô nhập thông tin Khách Hàng
    @FXML private javafx.scene.control.TextField kh_txt_tenKhachHang;
    @FXML private javafx.scene.control.TextField kh_txt_soDienThoai;

    // Các ô nhập liệu bên trái
    @FXML private javafx.scene.control.ComboBox<String> kh_cb_tenDanhMuc;
    @FXML private javafx.scene.control.ComboBox<String> kh_cb_tenSanPham;
    @FXML private javafx.scene.control.ComboBox<String> kh_cb_donVi;
    @FXML private javafx.scene.control.TextField kh_txt_soLuong;
    
    // --- KHU VỰC SẢN PHẨM BÀY BÁN (SPBB) ---
    @FXML private javafx.scene.control.TableView<SanPhamBayBan> spbb_tableView;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> spbb_col_maSanPham; 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> spbb_col_tenSanPham;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> spbb_col_donVi;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Double> spbb_col_giaBan;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> spbb_col_trangThai; 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, java.sql.Date> spbb_col_ngayTao;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, String> spbb_col_tenDanhMuc;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Integer> spbb_col_maNguoiDung;
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, Integer> spbb_col_soLuong; // so luong mat hang 
    @FXML private javafx.scene.control.TableColumn<SanPhamBayBan, java.sql.Date> spbb_col_hanSuDung; // them tinh nang hien thi mau

    @FXML private javafx.scene.control.ComboBox<String> spbb_cb_maDanhMuc;
    @FXML private javafx.scene.control.ComboBox<String> spbb_cb_tenSanPham;
    @FXML private javafx.scene.control.ComboBox<String> spbb_cb_donVi;
    @FXML private javafx.scene.control.TextField spbb_txt_soLuong;

    @FXML private javafx.scene.control.Button spbb_btn_them;
    @FXML private javafx.scene.control.Button spbb_btn_xoa;
    
    // --- KHU VỰC TỒN KHO (TK) ---
    @FXML private javafx.scene.control.TableView<SanPhamTonKho> tk_tableView;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, String> tk_col_maSanPham; 
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, String> tk_col_tenSanPham;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, String> tk_col_donVi;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, Double> tk_col_giaNhap;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, Double> tk_col_giaBan;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, Integer> tk_col_soLuong; 
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, Integer> tk_col_maDanhMuc;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, String> tk_col_tenDanhMuc;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, Integer> tk_col_maNguoiDung;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, java.sql.Date> tk_col_ngayTao;
    @FXML private javafx.scene.control.TableColumn<SanPhamTonKho, java.sql.Date> tk_col_hanSuDung;

    // Các ô nhập liệu Tồn Kho
    @FXML private javafx.scene.control.ComboBox<String> tk_cb_tenDanhMuc;
    @FXML private javafx.scene.control.ComboBox<String> tk_cb_tenSanPham;
    @FXML private javafx.scene.control.ComboBox<String> tk_cb_donVi;
    @FXML private javafx.scene.control.TextField tk_txt_soLuong;
    @FXML private javafx.scene.control.TextField tk_txt_giaNhap;
    @FXML private javafx.scene.control.TextField tk_txt_giaBan;

        @FXML private javafx.scene.control.Button tk_btn_them;
    @FXML private javafx.scene.control.Button tk_btn_xoa;
    @FXML private javafx.scene.control.Button tk_btn_sua;

    // ========================================================
    // --- KHU VỰC NHÀ CUNG CẤP (NHẬP HÀNG) ---
    // ========================================================
    @FXML private javafx.scene.control.TableView<NhaCungCap> ncc_tableView;
    @FXML private javafx.scene.control.TableColumn<NhaCungCap, Integer> ncc_col_maNCC;
    @FXML private javafx.scene.control.TableColumn<NhaCungCap, String> ncc_col_tenNCC;
    @FXML private javafx.scene.control.TableColumn<NhaCungCap, String> ncc_col_sdt;
    @FXML private javafx.scene.control.TableColumn<NhaCungCap, String> ncc_col_diaChi;
    @FXML private javafx.scene.control.TableColumn<NhaCungCap, Integer> ncc_col_maNguoiDung;

    @FXML private javafx.scene.control.ComboBox<String> ncc_cb_tenNCC;
    @FXML private javafx.scene.control.ComboBox<String> ncc_cb_danhMuc;
    @FXML private javafx.scene.control.ComboBox<String> ncc_cb_tenSP;
    @FXML private javafx.scene.control.ComboBox<String> ncc_cb_donVi;
    @FXML private javafx.scene.control.TextField ncc_txt_soLuong;

    @FXML private javafx.scene.control.TableView<GioHangNhap> nhap_tableView_gioHang;
    @FXML private javafx.scene.control.TableColumn<GioHangNhap, String> nhap_col_tenSP;
    @FXML private javafx.scene.control.TableColumn<GioHangNhap, String> nhap_col_donVi;
    @FXML private javafx.scene.control.TableColumn<GioHangNhap, Integer> nhap_col_soLuong;
    @FXML private javafx.scene.control.TableColumn<GioHangNhap, Double> nhap_col_giaNhap;
    @FXML private javafx.scene.control.TableColumn<GioHangNhap, Double> nhap_col_thanhTien;

    @FXML private javafx.scene.control.Button ncc_btn_nhapHang;
    @FXML private javafx.scene.control.Button ncc_btn_xoaHang;
    @FXML private javafx.scene.control.Button ncc_btn_suaThongTin;
    @FXML private javafx.scene.control.Button ncc_btn_xuatPhieuNhap;

    // Danh sách lưu tạm giỏ hàng nhập trong RAM
    private ObservableList<GioHangNhap> danhSachGioHangNhap = FXCollections.observableArrayList();
    
    
    // ==========================================
    // LÔ 3: CÁC HÀM HỆ THỐNG
    // ==========================================
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        displayProfile(); 
        
        // --- GỌI CÁC HÀM NẠP DỮ LIỆU BAN ĐẦU LÊN GIAO DIỆN ---
        dashboardHienThiTongKhachHang();
        dashboardHienThiCanhBao(); // <--- GỌI HÀM CẢNH BÁO Ở ĐÂY
        
        spbbHienThiDanhMuc(); 
        spbbShowData(); // <--- THÊM DÒNG NÀY ĐỂ MỞ APP LÀ THẤY BẢNG LUÔN
        
        // --- KHỞI ĐỘNG TAB KHÁCH HÀNG (BÁN HÀNG) ---
        if(kh_tableView_sanPham != null) {
            khShowDataSanPham();
            khHienThiDanhMuc();
        }

        // Lắng nghe sự kiện ComboBox
        if (kh_cb_tenDanhMuc != null) {
            kh_cb_tenDanhMuc.setOnAction(event -> khHienThiSanPhamTheoDanhMuc());
        }
        if (kh_cb_tenSanPham != null) {
            kh_cb_tenSanPham.setOnAction(event -> khHienThiDonViTheoSanPham());
        }

        // (Nếu bạn đã gắn fx:id cho 2 nút Thêm/Xóa giỏ hàng như mình hướng dẫn ở tin nhắn trước, thì kích hoạt luôn ở đây)
        if (kh_btn_them != null) {
            kh_btn_them.setOnAction(event -> khThemVaoGioHang());
        }
        if (kh_btn_xoa != null) {
            kh_btn_xoa.setOnAction(event -> khXoaKhoiGioHang());
        }
        // Đánh thức nút Xuất Hóa Đơn
        if (kh_btn_xuatHoaDon != null) {
            kh_btn_xuatHoaDon.setOnAction(event -> khXuatHoaDon());
        }
        
        // =======================================================
        // THÊM ĐOẠN NÀY: ÉP COMBOBOX PHẢI LẮNG NGHE SỰ KIỆN CLICK
        // =======================================================
        if (spbb_cb_maDanhMuc != null) {
            // Khi chọn Danh Mục -> Tự động gọi hàm lọc Sản Phẩm
            spbb_cb_maDanhMuc.setOnAction(event -> spbbHienThiSanPhamTheoDanhMuc());
        }
        
        if (spbb_cb_tenSanPham != null) {
            // Khi chọn Sản Phẩm -> Tự động gọi hàm lọc Đơn Vị
            spbb_cb_tenSanPham.setOnAction(event -> spbbHienThiDonViTheoSanPham());
        }
        if (spbb_btn_them != null) {
            spbb_btn_them.setOnAction(event -> spbbThemSanPham());
        }
        
        if (spbb_btn_xoa != null) {
            spbb_btn_xoa.setOnAction(event -> spbbXoaSanPham());
        }
        // =======================================================
        
        
        // Ép Tab Trang Chủ hiện ra, giấu các tab khác
        if(form_TrangChu != null) {
            form_TrangChu.setVisible(true);
            form_KhachHang.setVisible(false);
            form_SanPhamBayBan.setVisible(false);
            form_TonKho.setVisible(false);
            form_NhaCungCap.setVisible(false);
        }
        // --- KHU VỰC TỒN KHO: KÍCH HOẠT COMBOBOX VÀ NÚT BẤM ---
        tkHienThiDanhMuc(); // Gọi hàm nạp danh mục cho Tồn Kho

        if (tk_cb_tenDanhMuc != null) {
            tk_cb_tenDanhMuc.setOnAction(event -> tkHienThiSanPhamTheoDanhMuc());
        }
        if (tk_cb_tenSanPham != null) {
            tk_cb_tenSanPham.setOnAction(event -> tkHienThiDonViTheoSanPham());
        }
        if (tk_btn_them != null) {
            tk_btn_them.setOnAction(event -> tkThemSanPham());
        }
        if (tk_btn_xoa != null) {
            tk_btn_xoa.setOnAction(event -> tkXoaSanPham());
        }
        // Khởi động bảng Tồn Kho
        if(tk_tableView != null) {
            tkShowData();
        }

        // Gắn sự kiện cho nút Sửa
        if(tk_btn_sua != null) {
            tk_btn_sua.setOnAction(event -> tkSuaThongTinSanPham());
        }

        // Bổ sung: Khi click vào bảng thì tự động bốc dữ liệu thả xuống các ô Nhập liệu
        if(tk_tableView != null) {
            tk_tableView.setOnMouseClicked(event -> {
                SanPhamTonKho sp = tk_tableView.getSelectionModel().getSelectedItem();
                if(sp != null) {
                    // Tự điền giá trị vào ô để sửa cho lẹ
                    tk_txt_giaNhap.setText(String.valueOf(sp.getGiaNhapMacDinh()));
                    tk_txt_giaBan.setText(String.valueOf(sp.getGiaBanMacDinh()));
                    // Bạn có thể setText thêm cho Combobox, Số lượng ở đây...
                }
            });
        }
        
        // --- KHỞI ĐỘNG TAB NHÀ CUNG CẤP ---
        if(ncc_tableView != null) {
            nccShowData();
            nccHienThiNhaCungCap();
            nccHienThiDanhMuc();
        }

        // Lắng nghe sự kiện ComboBox
        if (ncc_cb_danhMuc != null) {
            ncc_cb_danhMuc.setOnAction(event -> nccHienThiSanPhamTheoDanhMuc());
        }
        if (ncc_cb_tenSP != null) {
            ncc_cb_tenSP.setOnAction(event -> nccHienThiDonViTheoSanPham());
        }

        // Lắng nghe sự kiện Nút bấm
        if (ncc_btn_nhapHang != null) {
            ncc_btn_nhapHang.setOnAction(event -> nccThemVaoGioHang());
        }
        if (ncc_btn_xoaHang != null) {
            ncc_btn_xoaHang.setOnAction(event -> nccXoaKhoiGioHang());
        }
        // Tính năng Sửa Thông Tin và Xuất Phiếu Nhập sẽ code ở bước tiếp theo!
        
        if (ncc_btn_suaThongTin != null) {
            ncc_btn_suaThongTin.setOnAction(event -> nccSuaThongTin());
        }
        
        if (ncc_btn_xuatPhieuNhap != null) {
            ncc_btn_xuatPhieuNhap.setOnAction(event -> nccXuatPhieuNhap());
        }
    }

    public void displayProfile() {
        String user = Data.username;
        String role = Data.role;      
        username_label.setText(user);
        role_label.setText(role);
    }

    public void switchForm(ActionEvent event) {
        // 0. Tab Trang Chủ
        if (event.getSource() == btn_TrangChu) {
            form_TrangChu.setVisible(true);
            form_KhachHang.setVisible(false);
            form_SanPhamBayBan.setVisible(false);
            form_TonKho.setVisible(false);
            form_NhaCungCap.setVisible(false);
        }
        // 1. Tab Khách Hàng 
        else if (event.getSource() == btn_KhachHang) {
            form_TrangChu.setVisible(false);
            form_KhachHang.setVisible(true);
            form_SanPhamBayBan.setVisible(false);
            form_TonKho.setVisible(false);
            form_NhaCungCap.setVisible(false);
        }
        // 2. Tab Sản Phẩm Bày Bán
        else if (event.getSource() == btn_SanPhamBayBan) {
            form_TrangChu.setVisible(false);
            form_KhachHang.setVisible(false);
            form_SanPhamBayBan.setVisible(true);
            form_TonKho.setVisible(false);
            form_NhaCungCap.setVisible(false);
        } 
        // 3. Tab Tồn Kho (CHỈ ADMIN)
        else if (event.getSource() == btn_TonKho) {
            if (Data.role != null && Data.role.equalsIgnoreCase("Admin")) {
                form_TrangChu.setVisible(false);
                form_KhachHang.setVisible(false);
                form_SanPhamBayBan.setVisible(false);
                form_TonKho.setVisible(true);
                form_NhaCungCap.setVisible(false);
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Từ chối truy cập");
                alert.setHeaderText(null);
                alert.setContentText("Tính năng này chỉ dành cho Quản lý (Admin)!");
                alert.showAndWait();
            }
        } 
        // 4. Tab Nhà Cung Cấp (CHỈ ADMIN)
        else if (event.getSource() == btn_NhaCungCap) {
            if (Data.role != null && Data.role.equalsIgnoreCase("Admin")) {
                form_TrangChu.setVisible(false);
                form_KhachHang.setVisible(false);
                form_SanPhamBayBan.setVisible(false);
                form_TonKho.setVisible(false);
                form_NhaCungCap.setVisible(true);
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Từ chối truy cập");
                alert.setHeaderText(null);
                alert.setContentText("Tính năng này chỉ dành cho Quản lý (Admin)!");
                alert.showAndWait();
            }
        }
    }

    public void logout(ActionEvent event) {
        try {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Xác nhận Đăng xuất");
            alert.setHeaderText(null);
            alert.setContentText("Bạn có chắc chắn muốn đăng xuất không?");
            
            if (alert.showAndWait().get().getText().equals("OK")) {
                username_label.getScene().getWindow().hide();
                javafx.scene.Parent root = javafx.fxml.FXMLLoader.load(getClass().getResource("/primary.fxml"));
                javafx.scene.Scene scene = new javafx.scene.Scene(root);
                javafx.stage.Stage stage = new javafx.stage.Stage();
                stage.setTitle("Đăng Nhập Hệ Thống");
                stage.setScene(scene);
                stage.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    // ==========================================
    // LÔ 4: CÁC HÀM NGHIỆP VỤ THEO TAB
    // ==========================================

    // --- NGHIỆP VỤ TRANG CHỦ ---
    public void dashboardHienThiTongKhachHang() {
        String sql = "SELECT COUNT(ma_doi_tuong_nhan) AS TongKhach FROM DOI_TUONG_NHAN";
        connect = Database.connectDB();
        try {
            int tongKhach = 0;
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            if (result.next()) {
                tongKhach = result.getInt("TongKhach");
            }
            if(dashboard_tongKhachHang != null) {
                dashboard_tongKhachHang.setText(String.valueOf(tongKhach));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // --- HÀM CẢNH BÁO HẠN SỬ DỤNG LÊN DASHBOARD ---
    public void dashboardHienThiCanhBao() {
        // SQL: Đếm các mặt hàng trên quầy có hạn sử dụng <= 3 ngày so với hôm nay
        String sql = "SELECT COUNT(*) AS SoLuongCanhBao "
                   + "FROM TON_KHO tk "
                   + "INNER JOIN SAN_PHAM sp ON tk.ma_san_pham = sp.ma_san_pham "
                   + "WHERE tk.ma_kho = 2 AND tk.so_luong_ton > 0 "
                   + "AND DATEDIFF(day, GETDATE(), sp.han_su_dung) <= 3";

        connect = Database.connectDB();
        try {
            int soLuong = 0;
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            if (result.next()) {
                soLuong = result.getInt("SoLuongCanhBao");
            }
            
            // 1. In con số lên thẻ Đỏ trên giao diện
            if(dashboard_tongHetHan != null) {
                dashboard_tongHetHan.setText(String.valueOf(soLuong));
            }

            // 2. Bật Popup cảnh báo giữa màn hình nếu có hàng sắp hỏng
            if (soLuong > 0) {
                Alert alert = new Alert(AlertType.WARNING);
                alert.setTitle("Cảnh Báo Hạn Sử Dụng");
                alert.setHeaderText("CÓ HÀNG SẮP HẾT HẠN TRÊN QUẦY!");
                alert.setContentText("Hệ thống phát hiện có " + soLuong + " mặt hàng đã hết hạn hoặc sẽ hết hạn trong 3 ngày tới. Vui lòng vào mục 'Sản Phẩm Bày Bán' để kiểm tra và xử lý ngay!");
                // Ép người dùng phải bấm OK thì mới xem được giao diện
                alert.showAndWait(); 
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // =========================================================
    // NGHIỆP VỤ BÁN HÀNG (GIỎ HÀNG & HÓA ĐƠN)
    // =========================================================
    // =========================================================
    // NGHIỆP VỤ BÁN HÀNG: HIỂN THỊ SẢN PHẨM & BỘ LỌC
    // =========================================================

    public void khShowDataSanPham() {
        // Tái sử dụng hàm rút dữ liệu của form Bày Bán (vì cùng lấy ma_kho = 2)
        ObservableList<SanPhamBayBan> khList = spbbGetData();

        kh_col_maSanPham.setCellValueFactory(new PropertyValueFactory<>("maSanPhamHienThi"));
        kh_col_tenSanPham.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        kh_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        kh_col_giaBan.setCellValueFactory(new PropertyValueFactory<>("giaBanMacDinh"));
        kh_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuongTrenQuay")); 
        kh_col_trangThai.setCellValueFactory(new PropertyValueFactory<>("trangThai"));
        kh_col_ngayTao.setCellValueFactory(new PropertyValueFactory<>("ngayTao"));
        kh_col_tenDanhMuc.setCellValueFactory(new PropertyValueFactory<>("tenDanhMuc"));
        kh_col_maNguoiDung.setCellValueFactory(new PropertyValueFactory<>("maNguoiDung"));
        kh_col_hanSuDung.setCellValueFactory(new PropertyValueFactory<>("hanSuDung"));

        kh_tableView_sanPham.setItems(khList);
        
        // NHUỘM MÀU CẢNH BÁO HẠN SỬ DỤNG
        kh_tableView_sanPham.setRowFactory(tv -> new javafx.scene.control.TableRow<SanPhamBayBan>() {
            @Override
            protected void updateItem(SanPhamBayBan item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty || item.getHanSuDung() == null) {
                    setStyle(""); 
                } else {
                    LocalDate today = LocalDate.now();
                    LocalDate han = item.getHanSuDung().toLocalDate();
                    long daysBetween = ChronoUnit.DAYS.between(today, han);

                    if (daysBetween < 0) {
                        setStyle("-fx-background-color: #ffcccc;"); // Đỏ: Đã quá hạn
                    } else if (daysBetween <= 3) {
                        setStyle("-fx-background-color: #fff0b3;"); // Vàng: Sắp hết hạn
                    } else {
                        setStyle(""); 
                    }
                }
            }
        });
    }

    // --- CÁC HÀM COMBOBOX CHO KHÁCH HÀNG ---
    public void khHienThiDanhMuc() {
        String sql = "SELECT ten_danh_muc FROM DANH_MUC";
        connect = Database.connectDB();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_danh_muc")); 
            }
            kh_cb_tenDanhMuc.setItems(listData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void khHienThiSanPhamTheoDanhMuc() {
        String selectedDanhMuc = kh_cb_tenDanhMuc.getSelectionModel().getSelectedItem();
        if (selectedDanhMuc == null) return; 
        String sql = "SELECT p.ten_san_pham FROM SAN_PHAM p "
                   + "INNER JOIN DANH_MUC c ON p.ma_danh_muc = c.ma_danh_muc "
                   + "INNER JOIN TON_KHO tk ON p.ma_san_pham = tk.ma_san_pham "
                   + "WHERE c.ten_danh_muc = ? AND tk.ma_kho = 2 AND tk.so_luong_ton > 0"; // Chỉ lấy hàng đang có trên quầy
        connect = Database.connectDB();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedDanhMuc);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_san_pham")); 
            }
            kh_cb_tenSanPham.setItems(listData);
            if(kh_cb_donVi != null) kh_cb_donVi.getItems().clear();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void khHienThiDonViTheoSanPham() {
        String selectedSanPham = kh_cb_tenSanPham.getSelectionModel().getSelectedItem();
        if (selectedSanPham == null) return;
        String sql = "SELECT don_vi FROM SAN_PHAM WHERE ten_san_pham = ?";
        connect = Database.connectDB();
        try {
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedSanPham);
            result = prepare.executeQuery();
            if (result.next()) {
                ObservableList<String> listDonVi = FXCollections.observableArrayList();
                listDonVi.add(result.getString("don_vi")); 
                kh_cb_donVi.setItems(listDonVi);
                kh_cb_donVi.getSelectionModel().selectFirst();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
    // --- 1. THÊM VÀO GIỎ HÀNG (HÓA ĐƠN TẠM) ---
    public void khThemVaoGioHang() {
        String tenSP = kh_cb_tenSanPham.getSelectionModel().getSelectedItem(); 
        String donVi = kh_cb_donVi.getSelectionModel().getSelectedItem();
        String soLuongText = kh_txt_soLuong.getText();

        // 1. Kiểm tra rỗng
        if (tenSP == null || soLuongText.isEmpty()) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng chọn sản phẩm và số lượng để thêm vào hóa đơn!");
            alert.showAndWait();
            return;
        }

        // 2. Kiểm tra xem người dùng có nhập đúng số không (chữ cái hoặc số âm là báo lỗi)
        int soLuongMua = 0;
        try {
            soLuongMua = Integer.parseInt(soLuongText);
            if (soLuongMua <= 0) throw new Exception();
        } catch (Exception e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Số lượng mua phải là một số nguyên dương hợp lệ!");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDB();
        try {
            // 3. Truy vấn SQL: Lấy Mã SP, Giá Bán VÀ Số lượng tồn trên quầy (ma_kho = 2)
            String sql = "SELECT sp.ma_san_pham, sp.gia_ban_mac_dinh, tk.so_luong_ton "
                       + "FROM SAN_PHAM sp "
                       + "INNER JOIN TON_KHO tk ON sp.ma_san_pham = tk.ma_san_pham "
                       + "WHERE sp.ten_san_pham = ? AND tk.ma_kho = 2";
            
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, tenSP);
            result = prepare.executeQuery();

            if (result.next()) {
                int maSP = result.getInt("ma_san_pham");
                double giaBan = result.getDouble("gia_ban_mac_dinh");
                int tonHienTai = result.getInt("so_luong_ton"); // Đây là số hàng còn trên quầy

                // 4. Kiểm tra xem món này đã có sẵn trong giỏ hàng chưa
                int soLuongDaCoTrongGio = 0;
                GioHang monDangCoTrongGio = null;
                
                for (GioHang gh : danhSachGioHang) {
                    if (gh.getMaSanPham() == maSP) {
                        soLuongDaCoTrongGio = gh.getSoLuong();
                        monDangCoTrongGio = gh;
                        break;
                    }
                }

                // 5. TỔNG số lượng khách muốn mua (Số đang gõ + Số đã nằm sẵn trong giỏ)
                int tongMuonMua = soLuongMua + soLuongDaCoTrongGio;

                // 6. KHÓA VAN AN TOÀN: Báo lỗi nếu đòi mua nhiều hơn số hàng đang có
                if (tongMuonMua > tonHienTai) {
                    Alert alert = new Alert(AlertType.WARNING);
                    alert.setTitle("Vượt Quá Số Lượng");
                    alert.setHeaderText("Không đủ hàng trên quầy!");
                    alert.setContentText("Sản phẩm '" + tenSP + "' chỉ còn " + tonHienTai + " " + donVi + " trên quầy.\n"
                                       + "(Trong giỏ của bạn đã có: " + soLuongDaCoTrongGio + " " + donVi + ").\n"
                                       + "Vui lòng nhập số lượng ít hơn!");
                    alert.showAndWait();
                    return; // Đuổi ra ngoài, không cho chạy tiếp lệnh thêm
                }

                // 7. ĐỦ HÀNG -> Tiến hành thêm vào giỏ
                if (monDangCoTrongGio != null) {
                    // Đã có trong giỏ -> Chỉ cần cập nhật cộng dồn số lượng mới
                    monDangCoTrongGio.setSoLuong(tongMuonMua);
                } else {
                    // Chưa có trong giỏ -> Tạo mới
                    GioHang monMoi = new GioHang(maSP, tenSP, giaBan, donVi, soLuongMua);
                    danhSachGioHang.add(monMoi);
                }

                // 8. Đổ danh sách này lên bảng nhỏ bên phải và dọn dẹp ô nhập
                khCapNhatBangGioHang();
                kh_txt_soLuong.setText("");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- 2. XÓA KHỎI GIỎ HÀNG ---
    public void khXoaKhoiGioHang() {
        GioHang monChon = kh_tableView_gioHang.getSelectionModel().getSelectedItem();
        if (monChon == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng click chọn một món trong hóa đơn để xóa!");
            alert.showAndWait();
            return;
        }
        // Xóa thẳng tay khỏi danh sách RAM
        danhSachGioHang.remove(monChon);
        khCapNhatBangGioHang();
    }

    // --- 3. ĐỔ DỮ LIỆU LÊN BẢNG GIỎ HÀNG ---
    public void khCapNhatBangGioHang() {
        kh_col_gioHang_tenSP.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        kh_col_gioHang_giaBan.setCellValueFactory(new PropertyValueFactory<>("giaBan"));
        kh_col_gioHang_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        kh_col_gioHang_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuong"));
        
        kh_col_gioHang_thanhTien.setCellValueFactory(new PropertyValueFactory<>("thanhTien"));
        
        kh_tableView_gioHang.setItems(danhSachGioHang);
        kh_tableView_gioHang.refresh(); // Ép bảng vẽ lại cho mượt
    }
    
    // --- 4. XUẤT HÓA ĐƠN (GOM DỮ LIỆU ĐỂ CHUẨN BỊ IN) ---
    // --- 4. XUẤT HÓA ĐƠN (CHUẨN LOGIC THỰC TẾ) ---
    // --- 4. XUẤT HÓA ĐƠN (CHUẨN LOGIC THỰC TẾ) ---
    public void khXuatHoaDon() {
        if (danhSachGioHang.isEmpty()) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Giỏ hàng đang trống! Vui lòng chọn sản phẩm trước khi xuất hóa đơn.");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDB();
        try {
            // KHÓA VAN AN TOÀN: Bắt đầu Giao dịch
            connect.setAutoCommit(false); 

            // ==========================================
            // BƯỚC 1: LẤY MÃ NGƯỜI DÙNG THỰC TẾ (Người đang đăng nhập)
            // ==========================================
            int maNguoiDung = -1;
            String sqlLayNguoiDung = "SELECT ma_nguoi_dung FROM NGUOI_DUNG WHERE ten_dang_nhap = ?"; 
            prepare = connect.prepareStatement(sqlLayNguoiDung);
            prepare.setString(1, Data.username);
            result = prepare.executeQuery();
            if (result.next()) {
                maNguoiDung = result.getInt("ma_nguoi_dung");
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setContentText("Lỗi hệ thống: Không tìm thấy thông tin tài khoản đang đăng nhập!");
                alert.showAndWait();
                return; 
            }

            // ==========================================
            // BƯỚC 2: TẠO KHÁCH HÀNG MỚI & LẤY MÃ TỰ ĐỘNG
            // ==========================================
            String tenKH = kh_txt_tenKhachHang.getText().trim();
            String sdtKH = kh_txt_soDienThoai.getText().trim();
            int maDoiTuongNhan = 0; 

            // Luôn tạo Khách mới. Nếu để trống thì tên là "Khách Vãng Lai"
            String sqlKH = "INSERT INTO DOI_TUONG_NHAN (ten_doi_tuong, so_dien_thoai) VALUES (?, ?)";
            prepare = connect.prepareStatement(sqlKH, java.sql.Statement.RETURN_GENERATED_KEYS);
            prepare.setNString(1, tenKH.isEmpty() ? "Khách Vãng Lai" : tenKH);
            prepare.setNString(2, sdtKH.isEmpty() ? "Không có" : sdtKH);
            prepare.executeUpdate();

            // SQL tự sinh ra mã bao nhiêu, Java tóm lấy số đó
            ResultSet rsKH = prepare.getGeneratedKeys();
            if (rsKH.next()) {
                maDoiTuongNhan = rsKH.getInt(1); 
            }

            // ==========================================
            // BƯỚC 3: TÍNH TỔNG TIỀN VÀ LƯU PHIẾU XUẤT
            // ==========================================
            double tongTien = 0;
            for (GioHang gh : danhSachGioHang) {
                tongTien += gh.getThanhTien();
            }

            String sqlPX = "INSERT INTO PHIEU_XUAT (ngay_xuat, tong_tien, ghi_chu, ma_nguoi_dung, ma_doi_tuong_nhan, ma_kho) "
                         + "VALUES (GETDATE(), ?, ?, ?, ?, 2)"; // 2 là quầy bán
            prepare = connect.prepareStatement(sqlPX, java.sql.Statement.RETURN_GENERATED_KEYS);
            prepare.setDouble(1, tongTien);
            prepare.setNString(2, "Bán hàng trực tiếp tại quầy");
            
            // TRUYỀN MÃ NGƯỜI DÙNG THẬT VÀO ĐÂY
            prepare.setInt(3, maNguoiDung); 
            // TRUYỀN MÃ KHÁCH HÀNG VỪA TẠO VÀO ĐÂY
            prepare.setInt(4, maDoiTuongNhan);
            prepare.executeUpdate();

            // Tóm lấy mã Hóa đơn (Phiếu Xuất) vừa sinh ra
            int maPhieuXuat = 0;
            ResultSet rsPX = prepare.getGeneratedKeys();
            if (rsPX.next()) {
                maPhieuXuat = rsPX.getInt(1);
            }

            // ==========================================
            // BƯỚC 4: LƯU CHI TIẾT PHIẾU XUẤT & TRỪ KHO QUẦY BÁN
            // ==========================================
            String sqlCTX = "INSERT INTO CHI_TIET_PHIEU_XUAT (ma_phieu_xuat, ma_san_pham, so_luong, don_gia) "
              + "VALUES (?, ?, ?, ?)";
            PreparedStatement prepCTX = connect.prepareStatement(sqlCTX);

            String sqlTruKho = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton - ?, ngay_cap_nhat = GETDATE() "
                             + "WHERE ma_san_pham = ? AND ma_kho = 2";
            PreparedStatement prepTruKho = connect.prepareStatement(sqlTruKho);

            for (GioHang gh : danhSachGioHang) {
                // Nhét vào bảng CHI TIẾT
                prepCTX.setInt(1, maPhieuXuat);
                prepCTX.setInt(2, gh.getMaSanPham());
                prepCTX.setInt(3, gh.getSoLuong());
                prepCTX.setDouble(4, gh.getGiaBan());
                prepCTX.executeUpdate();

                // Trừ hàng trên quầy
                prepTruKho.setInt(1, gh.getSoLuong());
                prepTruKho.setInt(2, gh.getMaSanPham());
                prepTruKho.executeUpdate();
            }

            // ==========================================
            // BƯỚC 5: CHỐT GIAO DỊCH VÀ HIỂN THỊ HÓA ĐƠN
            // ==========================================
            connect.commit(); 

            // 1. Copy giỏ hàng ra một danh sách riêng để đem đi in
            ObservableList<GioHang> danhSachInBill = FXCollections.observableArrayList(danhSachGioHang);
            double tongTienInBill = tongTien;
            int maKhachInBill = maDoiTuongNhan;

            // 2. Xóa sạch giỏ hàng và ô nhập liệu trên màn hình chính
            danhSachGioHang.clear();
            khCapNhatBangGioHang();
            kh_txt_tenKhachHang.setText("");
            kh_txt_soDienThoai.setText("");
            khShowDataSanPham();
            spbbShowData();

            // 3. MỞ CỬA SỔ HÓA ĐƠN VÀ TRUYỀN DỮ LIỆU
            try {
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/HoaDon.fxml"));
                javafx.scene.Parent root = loader.load();

                // Lấy Controller của tờ Hóa Đơn
                HoaDonController hdController = loader.getController();

                // Truyền danh sách, mã khách và tổng tiền sang tờ Hóa Đơn
                hdController.setDuLieuHoaDon(danhSachInBill, maKhachInBill, tongTienInBill);

                // Bật cửa sổ popup lên
                javafx.stage.Stage stage = new javafx.stage.Stage();
                stage.setTitle("Chi Tiết Hóa Đơn");
                stage.setScene(new javafx.scene.Scene(root));
                stage.show();

                // Thông báo thành công
                Alert successAlert = new Alert(AlertType.INFORMATION);
                successAlert.setTitle("Thành Công");
                successAlert.setHeaderText("CHỐT ĐƠN THÀNH CÔNG!");
                String maHoaDonFormat = String.format("HD%03d", maPhieuXuat); 
                String maKhachHangFormat = String.format("KH%03d", maDoiTuongNhan); 
                successAlert.setContentText("Hệ thống đã lưu Hóa Đơn: " + maHoaDonFormat + "\nKhách hàng: " + maKhachHangFormat);
                successAlert.showAndWait();

            } catch (Exception ex) {
                ex.printStackTrace();
                Alert err = new Alert(AlertType.ERROR);
                err.setContentText("Lỗi khi mở giao diện Hóa đơn: " + ex.getMessage());
                err.showAndWait();
            }

        } catch (Exception e) {
            try { 
                connect.rollback(); 
            } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            
            Alert errAlert = new Alert(AlertType.ERROR);
            errAlert.setContentText("Lỗi khi lưu hóa đơn. Hệ thống đã hủy giao dịch để bảo toàn dữ liệu!");
            errAlert.showAndWait();
        } finally {
            try { 
                connect.setAutoCommit(true); 
            } catch (Exception ex) { ex.printStackTrace(); }
        }
    }    
      
    // Nghiệp vụ Sản Phẩm Bày Bán 
    // 1. Đổ dữ liệu vào ComboBox Danh Mục
    public void spbbHienThiDanhMuc() {
        String sql = "SELECT ten_danh_muc FROM DANH_MUC";
        connect = Database.connectDB();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_danh_muc")); 
            }
            spbb_cb_maDanhMuc.setItems(listData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 2. Lọc Sản Phẩm theo Danh Mục
    public void spbbHienThiSanPhamTheoDanhMuc() {
        String selectedDanhMuc = spbb_cb_maDanhMuc.getSelectionModel().getSelectedItem();
        if (selectedDanhMuc == null) return; 
        String sql = "SELECT p.ten_san_pham FROM SAN_PHAM p "
                   + "INNER JOIN DANH_MUC c ON p.ma_danh_muc = c.ma_danh_muc "
                   + "WHERE c.ten_danh_muc = ?";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedDanhMuc);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_san_pham")); 
            }
            spbb_cb_tenSanPham.setItems(listData);
            if(spbb_cb_donVi != null) spbb_cb_donVi.getItems().clear();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 3. Tạo list Đơn Vị theo Sản Phẩm (Đã sửa cho hợp với ô nhập tay)
    
    public void spbbHienThiDonViTheoSanPham() {
        String selectedSanPham = spbb_cb_tenSanPham.getSelectionModel().getSelectedItem();
        if (selectedSanPham == null) return;
        
        String sql = "SELECT don_vi FROM SAN_PHAM WHERE ten_san_pham = ?";
        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedSanPham);
            result = prepare.executeQuery();
            
            if (result.next()) {
                String donViGoc = result.getString("don_vi"); 
                ObservableList<String> listDonVi = FXCollections.observableArrayList();
                
                // Chỉ nạp đúng cái đơn vị gốc (VD: "kg", "mớ") thay vì đếm từ 1-10
                listDonVi.add(donViGoc); 
                spbb_cb_donVi.setItems(listDonVi);
                
                // Tự động chọn luôn đơn vị đó cho nhân viên đỡ phải bấm
                spbb_cb_donVi.getSelectionModel().selectFirst();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- NGHIỆP VỤ SẢN PHẨM BÀY BÁN (SPBB) ---
    
    // =========================================================
    // 1. HÀM THỰC THI GIAO DỊCH CHUYỂN KHO (Gắn vào nút Thêm)
    // =========================================================
    public void spbbThemSanPham() {
        String tenSP = spbb_cb_tenSanPham.getSelectionModel().getSelectedItem();
        String soLuongText = spbb_txt_soLuong.getText(); 
        String donViChon = spbb_cb_donVi.getSelectionModel().getSelectedItem();
        
        if (tenSP == null || soLuongText.isEmpty() ||donViChon ==null ) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Vui lòng chọn sản phẩm và nhập số lượng muốn rút từ kho!");
            alert.showAndWait();
            return;
        }

        int soLuongXuat = 0;
        try {
            soLuongXuat = Integer.parseInt(soLuongText);
            if (soLuongXuat <= 0) throw new Exception();
        } catch (Exception e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Số lượng phải là số nguyên dương hợp lệ!");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDb();
        try {
            // KHÓA VAN AN TOÀN: BẮT ĐẦU TRANSACTION
            connect.setAutoCommit(false); 

            // Bước 1: Tìm mã của sản phẩm vừa chọn
            String sqlTimMaSP = "SELECT ma_san_pham FROM SAN_PHAM WHERE ten_san_pham = ?";
            prepare = connect.prepareStatement(sqlTimMaSP);
            prepare.setNString(1, tenSP);
            result = prepare.executeQuery();
            
            int maSP = 0;
            if (result.next()) {
                maSP = result.getInt("ma_san_pham");
            } else { return; }

            // Bước 2: Kiểm tra KHO TỔNG (ma_kho = 1) xem có đủ hàng không
            String sqlCheckKho = "SELECT so_luong_ton FROM TON_KHO WHERE ma_san_pham = ? AND ma_kho = 1";
            prepare = connect.prepareStatement(sqlCheckKho);
            prepare.setInt(1, maSP);
            result = prepare.executeQuery();

            if (result.next()) {
                int tonHienTai = result.getInt("so_luong_ton");
                if (tonHienTai < soLuongXuat) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setContentText("Kho tổng không đủ hàng! Hiện chỉ còn: " + tonHienTai);
                    alert.showAndWait();
                    connect.rollback(); // Hoàn tác
                    return;
                }
                
                // Bước 3: ĐỦ HÀNG -> Trừ hàng ở KHO TỔNG (ma_kho = 1)
                String sqlTruKho = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton - ?, ngay_cap_nhat = GETDATE() "
                                 + "WHERE ma_san_pham = ? AND ma_kho = 1";
                prepare = connect.prepareStatement(sqlTruKho);
                prepare.setInt(1, soLuongXuat);
                prepare.setInt(2, maSP);
                prepare.executeUpdate();

                // Bước 4: Chuyển hàng ra QUẦY BÁN (ma_kho = 2)
                // Kiểm tra xem trên quầy đã từng bày món này chưa
                String sqlCheckQuay = "SELECT * FROM TON_KHO WHERE ma_san_pham = ? AND ma_kho = 2";
                prepare = connect.prepareStatement(sqlCheckQuay);
                prepare.setInt(1, maSP);
                ResultSet rsQuay = prepare.executeQuery();

                if (rsQuay.next()) {
                    // Đã có trên quầy -> Cộng dồn số lượng
                    String sqlCongQuay = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton + ?, ngay_cap_nhat = GETDATE() "
                                       + "WHERE ma_san_pham = ? AND ma_kho = 2";
                    prepare = connect.prepareStatement(sqlCongQuay);
                    prepare.setInt(1, soLuongXuat);
                    prepare.setInt(2, maSP);
                    prepare.executeUpdate();
                } else {
                    // Chưa có trên quầy -> Tạo dòng mới cho quầy
                    String sqlThemQuay = "INSERT INTO TON_KHO (ma_san_pham, ma_kho, so_luong_ton, ngay_cap_nhat) "
                                       + "VALUES (?, 2, ?, GETDATE())";
                    prepare = connect.prepareStatement(sqlThemQuay);
                    prepare.setInt(1, maSP);
                    prepare.setInt(2, soLuongXuat);
                    prepare.executeUpdate();
                }

                // CHỐT GIAO DỊCH! ÁP DỤNG MỌI SỰ THAY ĐỔI
                connect.commit(); 

                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setContentText("Đã xuất " + soLuongXuat + " " + tenSP + " ra quầy bán thành công!");
                alert.showAndWait();
                
                // Reset sạch sẽ 3 ô chọn để nhập món tiếp theo
                spbb_cb_tenSanPham.getSelectionModel().clearSelection();
                spbb_cb_donVi.getItems().clear(); 
                spbb_txt_soLuong.setText("");
                
                // load lai bang 
                spbbShowData();
                tkShowData();
                khShowDataSanPham();

            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setContentText("Sản phẩm này hiện không có trong Kho tổng!");
                alert.showAndWait();
                connect.rollback();
            }
        } catch (Exception e) {
            try { connect.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { connect.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
    // =========================================================
    // 4. HÀM XÓA SẢN PHẨM KHỎI QUẦY (TRẢ VỀ KHO TỔNG)
    // =========================================================
    public void spbbXoaSanPham() { // ham xoa san pham 
        // 1. Lấy dòng dữ liệu mà nhân viên đang click chọn trên bảng
        SanPhamBayBan spChon = spbb_tableView.getSelectionModel().getSelectedItem();
        
        if (spChon == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng click chọn một sản phẩm trên bảng để xóa!");
            alert.showAndWait();
            return;
        }

        // Hiện bảng hỏi cho chắc chắn
        Alert confirm = new Alert(AlertType.CONFIRMATION);
        confirm.setContentText("Bạn có chắc chắn muốn xóa " + spChon.getTenSanPham() + " khỏi quầy và trả về Kho tổng?");
        if (confirm.showAndWait().get() != javafx.scene.control.ButtonType.OK) {
            return;
        }

        connect = Database.connectDb();
        try {
            connect.setAutoCommit(false); // Bắt đầu Giao dịch (Transaction)

            int maSP = spChon.getMaSanPham();
            int soLuongTraVe = spChon.getSoLuongTrenQuay();

            // Bước 1: Cộng trả lại số lượng cho KHO TỔNG (ma_kho = 1)
            String sqlCongKhoTong = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton + ?, ngay_cap_nhat = GETDATE() "
                                  + "WHERE ma_san_pham = ? AND ma_kho = 1";
            prepare = connect.prepareStatement(sqlCongKhoTong);
            prepare.setInt(1, soLuongTraVe);
            prepare.setInt(2, maSP);
            prepare.executeUpdate();

            // Bước 2: Xóa mặt hàng này khỏi QUẦY BÁN (ma_kho = 2)
            String sqlXoaQuay = "DELETE FROM TON_KHO WHERE ma_san_pham = ? AND ma_kho = 2";
            prepare = connect.prepareStatement(sqlXoaQuay);
            prepare.setInt(1, maSP);
            prepare.executeUpdate();

            connect.commit(); // Chốt giao dịch!

            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setContentText("Đã trả hàng về Kho tổng thành công!");
            alert.showAndWait();

            // Load lại bảng
            spbbShowData();
            tkShowData();
            khShowDataSanPham();

        } catch (Exception e) {
            try { connect.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { connect.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    } 


    // =========================================================
    // 2. HÀM LẤY DỮ LIỆU TỪ "QUẦY BÁN" ĐỂ ĐỔ LÊN BẢNG
    // =========================================================
    public ObservableList<SanPhamBayBan> spbbGetData() {
        ObservableList<SanPhamBayBan> listData = FXCollections.observableArrayList();
        // Lệnh SQL thần thánh kết hợp Sản Phẩm và Tồn Kho (Chỉ lấy ma_kho = 2)
        String sql = "SELECT sp.ma_san_pham, sp.ten_san_pham, sp.don_vi, sp.gia_ban_mac_dinh, "
                   + "tk.so_luong_ton, sp.trang_thai, sp.ngay_tao, dm.ten_danh_muc, sp.ma_nguoi_dung , sp.han_su_dung "
                   + "FROM SAN_PHAM sp "
                   + "INNER JOIN TON_KHO tk ON sp.ma_san_pham = tk.ma_san_pham "
                   + "INNER JOIN DANH_MUC dm ON sp.ma_danh_muc = dm.ma_danh_muc " // <--- Sửa lại chỗ này
                   + "WHERE tk.ma_kho = 2 AND tk.so_luong_ton > 0"; 

        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()) {
                SanPhamBayBan sp = new SanPhamBayBan(
                        result.getInt("ma_san_pham"),
                        result.getNString("ten_san_pham"),
                        result.getNString("don_vi"),
                        result.getDouble("gia_ban_mac_dinh"),
                        result.getInt("so_luong_ton"), 
                        result.getInt("trang_thai") == 1 ? "Còn hàng" : "Hết hàng", 
                        result.getDate("ngay_tao"),
                        result.getNString("ten_danh_muc"),
                        result.getInt("ma_nguoi_dung"),
                        result.getDate("han_su_dung")
                );
                listData.add(sp);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return listData;
    }
    

    // =========================================================
    // 3. HÀM HIỂN THỊ DỮ LIỆU LÊN GIAO DIỆN
    // =========================================================
    public void spbbShowData() {
        ObservableList<SanPhamBayBan> spbbList = spbbGetData();

        spbb_col_maSanPham.setCellValueFactory(new PropertyValueFactory<>("maSanPhamHienThi"));
        spbb_col_tenSanPham.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        spbb_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        spbb_col_giaBan.setCellValueFactory(new PropertyValueFactory<>("giaBanMacDinh"));
        spbb_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuongTrenQuay")); // Cột số lượng mới
        spbb_col_trangThai.setCellValueFactory(new PropertyValueFactory<>("trangThai"));
        spbb_col_ngayTao.setCellValueFactory(new PropertyValueFactory<>("ngayTao"));
        spbb_col_tenDanhMuc.setCellValueFactory(new PropertyValueFactory<>("tenDanhMuc"));
        spbb_col_maNguoiDung.setCellValueFactory(new PropertyValueFactory<>("maNguoiDung"));
        spbb_col_hanSuDung.setCellValueFactory(new PropertyValueFactory<>("hanSuDung"));

        spbb_tableView.setItems(spbbList);
        
        // ========================================================
        // TÍNH NĂNG CẢNH BÁO: TỰ ĐỘNG ĐỔI MÀU DÒNG THEO HẠN SỬ DỤNG
        // ========================================================
        spbb_tableView.setRowFactory(tv -> new javafx.scene.control.TableRow<SanPhamBayBan>() {
            @Override
            protected void updateItem(SanPhamBayBan item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty || item.getHanSuDung() == null) {
                    setStyle(""); // Dòng trống thì không tô màu
                } else {
                    // Lấy ngày hôm nay
                    LocalDate today = LocalDate.now();
                    // Lấy hạn sử dụng của món hàng
                    LocalDate han = item.getHanSuDung().toLocalDate();
                    
                    // Tính khoảng cách giữa 2 ngày
                    long daysBetween = ChronoUnit.DAYS.between(today, han);

                    if (daysBetween < 0) {
                        // Đã quá hạn -> Tô nền ĐỎ NHẠT
                        setStyle("-fx-background-color: #ffcccc;"); 
                    } else if (daysBetween <= 3) {
                        // Còn dưới 3 ngày -> Tô nền VÀNG NHẠT cảnh báo
                        setStyle("-fx-background-color: #fff0b3;"); 
                    } else {
                        // An toàn -> Trắng bình thường
                        setStyle(""); 
                    }
                }
            }
        }
        );
    }
    // =========================================================
    // NGHIỆP VỤ TỒN KHO (KHO TỔNG - MA_KHO = 1)
    // =========================================================

    public ObservableList<SanPhamTonKho> tkGetData() {
        ObservableList<SanPhamTonKho> listData = FXCollections.observableArrayList();
        String sql = "SELECT sp.ma_san_pham, sp.ten_san_pham, sp.don_vi, sp.gia_nhap_mac_dinh, sp.gia_ban_mac_dinh, "
                   + "tk.so_luong_ton, sp.ma_danh_muc, dm.ten_danh_muc, sp.ma_nguoi_dung, sp.ngay_tao, sp.han_su_dung "
                   + "FROM SAN_PHAM sp "
                   + "INNER JOIN TON_KHO tk ON sp.ma_san_pham = tk.ma_san_pham "
                   + "INNER JOIN DANH_MUC dm ON sp.ma_danh_muc = dm.ma_danh_muc " 
                   + "WHERE tk.ma_kho = 1"; // <-- Khác biệt: Chỉ lấy kho 1

        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                SanPhamTonKho sp = new SanPhamTonKho(
                        result.getInt("ma_san_pham"),
                        result.getNString("ten_san_pham"),
                        result.getNString("don_vi"),
                        result.getDouble("gia_nhap_mac_dinh"),
                        result.getDouble("gia_ban_mac_dinh"),
                        result.getInt("so_luong_ton"), 
                        result.getInt("ma_danh_muc"),
                        result.getNString("ten_danh_muc"), 
                        result.getInt("ma_nguoi_dung"),
                        result.getDate("ngay_tao"),
                        result.getDate("han_su_dung")
                );
                listData.add(sp);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return listData;
    }

    public void tkShowData() {
        ObservableList<SanPhamTonKho> tkList = tkGetData();
        tk_col_maSanPham.setCellValueFactory(new PropertyValueFactory<>("maSanPhamHienThi"));
        tk_col_tenSanPham.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        tk_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        tk_col_giaNhap.setCellValueFactory(new PropertyValueFactory<>("giaNhapMacDinh"));
        tk_col_giaBan.setCellValueFactory(new PropertyValueFactory<>("giaBanMacDinh"));
        tk_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuongTon")); 
        tk_col_maDanhMuc.setCellValueFactory(new PropertyValueFactory<>("maDanhMuc"));
        tk_col_tenDanhMuc.setCellValueFactory(new PropertyValueFactory<>("tenDanhMuc"));
        tk_col_maNguoiDung.setCellValueFactory(new PropertyValueFactory<>("maNguoiDung"));
        tk_col_ngayTao.setCellValueFactory(new PropertyValueFactory<>("ngayTao"));
        tk_col_hanSuDung.setCellValueFactory(new PropertyValueFactory<>("hanSuDung"));

        tk_tableView.setItems(tkList);
        
        // NHUỘM MÀU CẢNH BÁO CHO BẢNG TỒN KHO
        tk_tableView.setRowFactory(tv -> new javafx.scene.control.TableRow<SanPhamTonKho>() {
            @Override
            protected void updateItem(SanPhamTonKho item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty || item.getHanSuDung() == null) {
                    setStyle(""); 
                } else {
                    LocalDate today = LocalDate.now();
                    LocalDate han = item.getHanSuDung().toLocalDate();
                    long daysBetween = ChronoUnit.DAYS.between(today, han);

                    if (daysBetween < 0) {
                        setStyle("-fx-background-color: #ffcccc;"); // Đỏ: Đã quá hạn
                    } else if (daysBetween <= 3) {
                        setStyle("-fx-background-color: #fff0b3;"); // Vàng: Sắp hết hạn
                    } else {
                        setStyle(""); 
                    }
                }
            }
        });
    }

    // --- TÍNH NĂNG ĐẶC QUYỀN ADMIN: SỬA GIÁ NHẬP / GIÁ BÁN ---
    public void tkSuaThongTinSanPham() {
        // Lấy sản phẩm đang được click trên bảng
        SanPhamTonKho spChon = tk_tableView.getSelectionModel().getSelectedItem();
        if (spChon == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng click chọn một sản phẩm trên bảng để sửa!");
            alert.showAndWait();
            return;
        }

        try {
            // Lấy giá trị từ 2 ô nhập liệu Giá
            double giaNhapMoi = Double.parseDouble(tk_txt_giaNhap.getText());
            double giaBanMoi = Double.parseDouble(tk_txt_giaBan.getText());

            if (giaNhapMoi < 0 || giaBanMoi < 0) throw new Exception();

            // Câu lệnh Update vào bảng SAN_PHAM
            String sqlUpdate = "UPDATE SAN_PHAM SET gia_nhap_mac_dinh = ?, gia_ban_mac_dinh = ? WHERE ma_san_pham = ?";
            connect = Database.connectDb();
            prepare = connect.prepareStatement(sqlUpdate);
            prepare.setDouble(1, giaNhapMoi);
            prepare.setDouble(2, giaBanMoi);
            prepare.setInt(3, spChon.getMaSanPham());
            prepare.executeUpdate();

            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setContentText("Đã cập nhật giá mới cho " + spChon.getTenSanPham() + " thành công!");
            alert.showAndWait();

            // Reset ô nhập và Load lại bảng
            tk_txt_giaNhap.setText("");
            tk_txt_giaBan.setText("");
            tkShowData(); 

        } catch (Exception e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Vui lòng nhập giá tiền là một con số hợp lệ!");
            alert.showAndWait();
        }
    }
    // =========================================================
    // CÁC HÀM LỌC COMBOBOX CHO TAB TỒN KHO
    // =========================================================
    public void tkHienThiDanhMuc() {
        String sql = "SELECT ten_danh_muc FROM DANH_MUC";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_danh_muc")); 
            }
            tk_cb_tenDanhMuc.setItems(listData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void tkHienThiSanPhamTheoDanhMuc() {
        String selectedDanhMuc = tk_cb_tenDanhMuc.getSelectionModel().getSelectedItem();
        if (selectedDanhMuc == null) return; 
        String sql = "SELECT p.ten_san_pham FROM SAN_PHAM p "
                   + "INNER JOIN DANH_MUC c ON p.ma_danh_muc = c.ma_danh_muc "
                   + "WHERE c.ten_danh_muc = ?";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedDanhMuc);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_san_pham")); 
            }
            tk_cb_tenSanPham.setItems(listData);
            if(tk_cb_donVi != null) tk_cb_donVi.getItems().clear();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void tkHienThiDonViTheoSanPham() {
        String selectedSanPham = tk_cb_tenSanPham.getSelectionModel().getSelectedItem();
        if (selectedSanPham == null) return;
        String sql = "SELECT don_vi FROM SAN_PHAM WHERE ten_san_pham = ?";
        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedSanPham);
            result = prepare.executeQuery();
            if (result.next()) {
                ObservableList<String> listDonVi = FXCollections.observableArrayList();
                listDonVi.add(result.getString("don_vi")); 
                tk_cb_donVi.setItems(listDonVi);
                tk_cb_donVi.getSelectionModel().selectFirst();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // =========================================================
    // TÍNH NĂNG ĐẶC QUYỀN ADMIN: THÊM VÀ XÓA TỒN KHO
    // =========================================================

    // --- 1. THÊM SẢN PHẨM (NHẬP HÀNG VÀO KHO TỔNG) ---
    public void tkThemSanPham() {
        String tenSP = tk_cb_tenSanPham.getSelectionModel().getSelectedItem();
        String soLuongText = tk_txt_soLuong.getText(); 
        
        if (tenSP == null || soLuongText.isEmpty()) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Vui lòng chọn sản phẩm và nhập số lượng muốn nhập vào kho!");
            alert.showAndWait();
            return;
        }

        int soLuongNhap = 0;
        try {
            soLuongNhap = Integer.parseInt(soLuongText);
            if (soLuongNhap <= 0) throw new Exception();
        } catch (Exception e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Số lượng nhập phải là số nguyên dương!");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDb();
        try {
            connect.setAutoCommit(false); 

            // 1. Tìm ma_san_pham
            String sqlTimMa = "SELECT ma_san_pham FROM SAN_PHAM WHERE ten_san_pham = ?";
            prepare = connect.prepareStatement(sqlTimMa);
            prepare.setNString(1, tenSP);
            result = prepare.executeQuery();
            int maSP = 0;
            if (result.next()) maSP = result.getInt("ma_san_pham");
            else return;

            // 2. Kiểm tra xem trong KHO TỔNG (ma_kho = 1) đã có mặt hàng này chưa
            String sqlCheckKho = "SELECT * FROM TON_KHO WHERE ma_san_pham = ? AND ma_kho = 1";
            prepare = connect.prepareStatement(sqlCheckKho);
            prepare.setInt(1, maSP);
            ResultSet rsKho = prepare.executeQuery();

            if (rsKho.next()) {
                // Đã có -> CỘNG DỒN số lượng
                String sqlUpdate = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton + ?, ngay_cap_nhat = GETDATE() WHERE ma_san_pham = ? AND ma_kho = 1";
                prepare = connect.prepareStatement(sqlUpdate);
                prepare.setInt(1, soLuongNhap);
                prepare.setInt(2, maSP);
                prepare.executeUpdate();
            } else {
                // Chưa có -> TẠO MỚI trong Kho Tổng
                String sqlInsert = "INSERT INTO TON_KHO (ma_san_pham, ma_kho, so_luong_ton, ngay_cap_nhat) VALUES (?, 1, ?, GETDATE())";
                prepare = connect.prepareStatement(sqlInsert);
                prepare.setInt(1, maSP);
                prepare.setInt(2, soLuongNhap);
                prepare.executeUpdate();
            }

            connect.commit();
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setContentText("Đã nhập thêm " + soLuongNhap + " " + tenSP + " vào Kho Tổng!");
            alert.showAndWait();

            // Làm sạch ô nhập và tải lại bảng
            tk_txt_soLuong.setText("");
            tkShowData();

        } catch (Exception e) {
            try { connect.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { connect.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    // --- 2. XÓA SẢN PHẨM (VỨT BỎ HẲN KHỎI KHO TỔNG) ---
    public void tkXoaSanPham() {
        SanPhamTonKho spChon = tk_tableView.getSelectionModel().getSelectedItem();
        
        if (spChon == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng click chọn một sản phẩm trên bảng để xóa khỏi Kho!");
            alert.showAndWait();
            return;
        }

        Alert confirm = new Alert(AlertType.CONFIRMATION);
        confirm.setContentText("CẢNH BÁO: Việc này sẽ HỦY BỎ hoàn toàn " + spChon.getTenSanPham() + " khỏi Kho Tổng. Bạn có chắc chắn?");
        if (confirm.showAndWait().get() != javafx.scene.control.ButtonType.OK) {
            return;
        }

        connect = Database.connectDb();
        try {
            // Lệnh xóa hẳn dòng dữ liệu của sản phẩm đó trong KHO TỔNG (ma_kho = 1)
            String sqlDelete = "DELETE FROM TON_KHO WHERE ma_san_pham = ? AND ma_kho = 1";
            prepare = connect.prepareStatement(sqlDelete);
            prepare.setInt(1, spChon.getMaSanPham());
            prepare.executeUpdate();

            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setContentText("Đã xóa vĩnh viễn sản phẩm khỏi Kho Tổng!");
            alert.showAndWait();

            tkShowData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // =========================================================
    // NGHIỆP VỤ NHÀ CUNG CẤP (NHẬP HÀNG)
    // =========================================================

    // --- 1. ĐỔ DỮ LIỆU LÊN BẢNG NHÀ CUNG CẤP ---
    public ObservableList<NhaCungCap> nccGetData() {
        ObservableList<NhaCungCap> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM NHA_CUNG_CAP";
        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                NhaCungCap ncc = new NhaCungCap(
                        result.getInt("ma_nha_cung_cap"),
                        result.getNString("ten_nha_cung_cap"),
                        result.getString("so_dien_thoai"),
                        result.getNString("dia_chi"),
                        result.getInt("ma_nguoi_dung")
                );
                listData.add(ncc);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return listData;
    }

    public void nccShowData() {
        ObservableList<NhaCungCap> nccList = nccGetData();
        ncc_col_maNCC.setCellValueFactory(new PropertyValueFactory<>("maNCC"));
        ncc_col_tenNCC.setCellValueFactory(new PropertyValueFactory<>("tenNCC"));
        ncc_col_sdt.setCellValueFactory(new PropertyValueFactory<>("soDienThoai"));
        ncc_col_diaChi.setCellValueFactory(new PropertyValueFactory<>("diaChi"));
        ncc_col_maNguoiDung.setCellValueFactory(new PropertyValueFactory<>("maNguoiDung"));
        ncc_tableView.setItems(nccList);
    }

    // --- 2. CÁC HÀM LỌC COMBOBOX ---
    public void nccHienThiNhaCungCap() {
        String sql = "SELECT ten_nha_cung_cap FROM NHA_CUNG_CAP";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_nha_cung_cap")); 
            }
            ncc_cb_tenNCC.setItems(listData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void nccHienThiDanhMuc() {
        String sql = "SELECT ten_danh_muc FROM DANH_MUC";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_danh_muc")); 
            }
            ncc_cb_danhMuc.setItems(listData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void nccHienThiSanPhamTheoDanhMuc() {
        String selectedDanhMuc = ncc_cb_danhMuc.getSelectionModel().getSelectedItem();
        if (selectedDanhMuc == null) return; 
        String sql = "SELECT p.ten_san_pham FROM SAN_PHAM p "
                   + "INNER JOIN DANH_MUC c ON p.ma_danh_muc = c.ma_danh_muc "
                   + "WHERE c.ten_danh_muc = ?";
        connect = Database.connectDb();
        try {
            ObservableList<String> listData = FXCollections.observableArrayList();
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedDanhMuc);
            result = prepare.executeQuery();
            while (result.next()) {
                listData.add(result.getString("ten_san_pham")); 
            }
            ncc_cb_tenSP.setItems(listData);
            if(ncc_cb_donVi != null) ncc_cb_donVi.getItems().clear();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void nccHienThiDonViTheoSanPham() {
        String selectedSanPham = ncc_cb_tenSP.getSelectionModel().getSelectedItem();
        if (selectedSanPham == null) return;
        String sql = "SELECT don_vi FROM SAN_PHAM WHERE ten_san_pham = ?";
        connect = Database.connectDb();
        try {
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, selectedSanPham);
            result = prepare.executeQuery();
            if (result.next()) {
                ObservableList<String> listDonVi = FXCollections.observableArrayList();
                listDonVi.add(result.getString("don_vi")); 
                ncc_cb_donVi.setItems(listDonVi);
                ncc_cb_donVi.getSelectionModel().selectFirst();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- 3. NGHIỆP VỤ GIỎ HÀNG NHẬP ---
    public void nccThemVaoGioHang() {
        String tenSP = ncc_cb_tenSP.getSelectionModel().getSelectedItem(); 
        String donVi = ncc_cb_donVi.getSelectionModel().getSelectedItem();
        String soLuongText = ncc_txt_soLuong.getText();

        if (tenSP == null || soLuongText.isEmpty()) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng chọn sản phẩm và số lượng để nhập hàng!");
            alert.showAndWait();
            return;
        }

        int soLuongNhap = 0;
        try {
            soLuongNhap = Integer.parseInt(soLuongText);
            if (soLuongNhap <= 0) throw new Exception();
        } catch (Exception e) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setContentText("Số lượng nhập phải là số nguyên dương hợp lệ!");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDb();
        try {
            // LƯU Ý: Ở đây chỉ móc GIA_NHAP_MAC_DINH, không quan tâm Tồn Kho vì mình đang nhập thêm vào!
            String sql = "SELECT ma_san_pham, gia_nhap_mac_dinh FROM SAN_PHAM WHERE ten_san_pham = ?";
            prepare = connect.prepareStatement(sql);
            prepare.setNString(1, tenSP);
            result = prepare.executeQuery();

            if (result.next()) {
                int maSP = result.getInt("ma_san_pham");
                double giaNhap = result.getDouble("gia_nhap_mac_dinh");

                GioHangNhap monDangCo = null;
                for (GioHangNhap gh : danhSachGioHangNhap) {
                    if (gh.getMaSanPham() == maSP) {
                        monDangCo = gh;
                        break;
                    }
                }

                if (monDangCo != null) {
                    monDangCo.setSoLuong(monDangCo.getSoLuong() + soLuongNhap);
                } else {
                    danhSachGioHangNhap.add(new GioHangNhap(maSP, tenSP, giaNhap, donVi, soLuongNhap));
                }

                nccCapNhatBangGioHang();
                ncc_txt_soLuong.setText("");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void nccXoaKhoiGioHang() {
        GioHangNhap monChon = nhap_tableView_gioHang.getSelectionModel().getSelectedItem();
        if (monChon == null) {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setContentText("Vui lòng click chọn một món để xóa khỏi giỏ nhập!");
            alert.showAndWait();
            return;
        }
        danhSachGioHangNhap.remove(monChon);
        nccCapNhatBangGioHang();
    }

    public void nccCapNhatBangGioHang() {
        nhap_col_tenSP.setCellValueFactory(new PropertyValueFactory<>("tenSanPham"));
        nhap_col_giaNhap.setCellValueFactory(new PropertyValueFactory<>("giaNhap"));
        nhap_col_donVi.setCellValueFactory(new PropertyValueFactory<>("donVi"));
        nhap_col_soLuong.setCellValueFactory(new PropertyValueFactory<>("soLuong"));
        nhap_col_thanhTien.setCellValueFactory(new PropertyValueFactory<>("thanhTien"));
        
        nhap_tableView_gioHang.setItems(danhSachGioHangNhap);
        nhap_tableView_gioHang.refresh(); 
    }
    // --- 4. TÍNH NĂNG THÊM / SỬA NHÀ CUNG CẤP BẰNG POPUP ---
    public void nccSuaThongTin() {
        // Lấy dòng đang được click trên bảng
        NhaCungCap nccChon = ncc_tableView.getSelectionModel().getSelectedItem();
        
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/SuaThongTinNcc.fxml"));
            javafx.scene.Parent root = loader.load();
            
            SuaThongTinNccController controller = loader.getController();
            
            // Nếu CÓ click chọn trên bảng -> Bật chế độ SỬA
            if (nccChon != null) {
                controller.setEditMode(nccChon);
            } 
            // Nếu KHÔNG click gì cả -> Giữ nguyên chế độ THÊM MỚI mặc định
            
            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setTitle(nccChon != null ? "Sửa Thông Tin Nhà Cung Cấp" : "Thêm Nhà Cung Cấp Mới");
            stage.setScene(new javafx.scene.Scene(root));
            
            // Lệnh showAndWait() cực kỳ quan trọng: Nó sẽ tạm dừng code ở đây, chờ đến khi bạn đóng cái Popup thì nó mới chạy dòng tiếp theo
            stage.showAndWait();
            
            // Dòng này chạy sau khi Popup đóng: Tự động load lại bảng và Combobox để cập nhật dữ liệu mới!
            nccShowData();
            nccHienThiNhaCungCap();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // --- 4. CHỐT ĐƠN VÀ XUẤT PHIẾU NHẬP KHO ---
    public void nccXuatPhieuNhap() {
        // 1. Kiểm tra giỏ hàng và Nhà cung cấp
        if (danhSachGioHangNhap.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Giỏ hàng nhập đang trống! Vui lòng thêm sản phẩm.");
            alert.showAndWait();
            return;
        }

        String tenNCC = ncc_cb_tenNCC.getSelectionModel().getSelectedItem();
        if (tenNCC == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Vui lòng chọn Nhà Cung Cấp ở góc trái trước khi chốt đơn!");
            alert.showAndWait();
            return;
        }

        connect = Database.connectDB();
        try {
            // KHÓA VAN AN TOÀN
            connect.setAutoCommit(false);

            // 2. Lấy Mã Người Dùng (Người đang đăng nhập)
            int maNguoiDung = -1;
            String sqlUser = "SELECT ma_nguoi_dung FROM NGUOI_DUNG WHERE ten_dang_nhap = ?";
            prepare = connect.prepareStatement(sqlUser);
            prepare.setString(1, Data.username);
            result = prepare.executeQuery();
            if (result.next()) maNguoiDung = result.getInt("ma_nguoi_dung");

            // 3. Lấy Mã Nhà Cung Cấp
            int maNCC = -1;
            String sqlNCC = "SELECT ma_nha_cung_cap FROM NHA_CUNG_CAP WHERE ten_nha_cung_cap = ?";
            prepare = connect.prepareStatement(sqlNCC);
            prepare.setNString(1, tenNCC);
            result = prepare.executeQuery();
            if (result.next()) maNCC = result.getInt("ma_nha_cung_cap");

            // 4. Tính Tổng Tiền
            double tongTien = 0;
            for (GioHangNhap gh : danhSachGioHangNhap) {
                tongTien += gh.getThanhTien();
            }

            // 5. Lưu thông tin vào bảng PHIEU_NHAP
            String sqlPN = "INSERT INTO PHIEU_NHAP (ngay_nhap, tong_tien, ghi_chu, ma_nha_cung_cap, ma_nguoi_dung) "
                         + "VALUES (GETDATE(), ?, ?, ?, ?)";
            prepare = connect.prepareStatement(sqlPN, java.sql.Statement.RETURN_GENERATED_KEYS);
            prepare.setDouble(1, tongTien);
            prepare.setNString(2, "Nhập hàng từ nhà cung cấp vào kho tổng");
            prepare.setInt(3, maNCC);
            prepare.setInt(4, maNguoiDung);
            prepare.executeUpdate();

            // Tóm lấy mã Phiếu Nhập vừa sinh ra
            int maPhieuNhap = 0;
            ResultSet rsPN = prepare.getGeneratedKeys();
            if (rsPN.next()) maPhieuNhap = rsPN.getInt(1);

            // 6. Lưu CHI_TIET_PHIEU_NHAP và CỘNG HÀNG VÀO KHO TỔNG (ma_kho = 1)
            String sqlCTPN = "INSERT INTO CHI_TIET_PHIEU_NHAP (ma_phieu_nhap, ma_san_pham, so_luong, don_gia) VALUES (?, ?, ?, ?)";
            PreparedStatement prepCT = connect.prepareStatement(sqlCTPN);

            // Lệnh UPDATE này sẽ CỘNG (+) số lượng vào kho tổng
            String sqlCongKho = "UPDATE TON_KHO SET so_luong_ton = so_luong_ton + ?, ngay_cap_nhat = GETDATE() "
                              + "WHERE ma_san_pham = ? AND ma_kho = 1";
            PreparedStatement prepKho = connect.prepareStatement(sqlCongKho);

            for (GioHangNhap gh : danhSachGioHangNhap) {
                // Nhét vào chi tiết
                prepCT.setInt(1, maPhieuNhap);
                prepCT.setInt(2, gh.getMaSanPham());
                prepCT.setInt(3, gh.getSoLuong());
                prepCT.setDouble(4, gh.getGiaNhap()); // Chú ý: Đây là Giá Nhập
                prepCT.executeUpdate();

                // Cộng vào Kho Tổng
                prepKho.setInt(1, gh.getSoLuong());
                prepKho.setInt(2, gh.getMaSanPham());
                prepKho.executeUpdate();
            }

            // ==========================================
            // 7. CHỐT GIAO DỊCH
            // ==========================================
            connect.commit();

            // 8. Copy dữ liệu ra để mang đi in (trước khi xóa giỏ)
            ObservableList<GioHangNhap> danhSachInPhieu = FXCollections.observableArrayList(danhSachGioHangNhap);
            double tongTienInPhieu = tongTien;
            int maNccInPhieu = maNCC;
            String tenNccInPhieu = tenNCC;

            // 9. Dọn dẹp giao diện
            danhSachGioHangNhap.clear();
            nccCapNhatBangGioHang();
            ncc_cb_tenNCC.getSelectionModel().clearSelection();
            ncc_txt_soLuong.setText("");
            
            // Ép bảng Tồn Kho load lại để thấy số lượng vừa được cộng thêm
            if (tk_tableView != null) {
                tkShowData();
            }

            // 10. MỞ CỬA SỔ PHIẾU NHẬP
            try {
                javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/PhieuNhap.fxml"));
                javafx.scene.Parent root = loader.load();

                // Gửi dữ liệu sang PhieuNhapController
                PhieuNhapController pnController = loader.getController();
                pnController.setDuLieuPhieuNhap(danhSachInPhieu, maNccInPhieu, tenNccInPhieu, tongTienInPhieu);

                javafx.stage.Stage stage = new javafx.stage.Stage();
                stage.setTitle("Chi Tiết Phiếu Nhập");
                stage.setScene(new javafx.scene.Scene(root));
                stage.show();

                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.setTitle("Thành Công");
                success.setHeaderText("NHẬP KHO THÀNH CÔNG!");
                success.setContentText("Mã Phiếu Nhập: PN" + String.format("%03d", maPhieuNhap) + "\nHàng đã được cộng vào Kho Tổng.");
                success.showAndWait();

            } catch(Exception ex) {
                ex.printStackTrace();
            }

        } catch (Exception e) {
            try { connect.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            e.printStackTrace();
            Alert err = new Alert(Alert.AlertType.ERROR);
            err.setContentText("Có lỗi xảy ra khi lưu phiếu nhập. Hệ thống đã hủy giao dịch để bảo toàn dữ liệu!");
            err.showAndWait();
        } finally {
            try { connect.setAutoCommit(true); } catch (Exception ex) { ex.printStackTrace(); }
        }
    }
}