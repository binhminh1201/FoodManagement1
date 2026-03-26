package com.mycompany.foodmanagement;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class PrimaryController implements Initializable {
    
    @FXML
    private AnchorPane si_loginForm;
    
    @FXML
    private TextField si_username;
    
    @FXML
    private PasswordField si_password;
    
    @FXML
    private Button si_loginBtn;
    
    @FXML
    private Hyperlink si_forgotPass;
    
    @FXML
    private AnchorPane su_signupForm;
    
    @FXML
    private TextField su_username;
    
    @FXML
    private PasswordField su_password;
    
    @FXML
    private ComboBox<?> su_question;
    
    @FXML
    private TextField su_answer;
    
    @FXML
    private Button su_signupBtn;
    
    @FXML
    private TextField fp_username;
    
    @FXML
    private AnchorPane fp_questionForm;
    
    @FXML
    private Button fp_proceedBtn;
    
    @FXML
    private ComboBox<?> fp_question;
    
    @FXML
    private TextField fp_answer;
    
    @FXML
    private Button fp_back;
    
    @FXML
    private AnchorPane np_newPassForm;
    
    @FXML
    private PasswordField np_newPassword;
    
    @FXML
    private PasswordField np_confirmPassword;
    
    @FXML
    private Button np_changePassBtn;
    
    @FXML
    private Button np_back;
    
    @FXML
    private AnchorPane side_form;
    
    @FXML
    private Button side_CreateBtn;
    
    @FXML
    private Button side_alreadyHave;
    
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;
    
    private Alert alert;
    
    public void loginBtn() {
        
        if (si_username.getText().isEmpty() || si_password.getText().isEmpty()) {
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Lỗi hệ thống");
            alert.setHeaderText(null);
            alert.setContentText("Sai tên đăng nhập hoặc mật khẩu!");
            alert.showAndWait();
        } else {
            
            String selectData = "SELECT ten_dang_nhap, mat_khau , vai_tro FROM NGUOI_DUNG WHERE ten_dang_nhap = ? and mat_khau = ?";
            
            connect = Database.connectDB();
            
            try {
                
                prepare = connect.prepareStatement(selectData);
                prepare.setString(1, si_username.getText());
                prepare.setString(2, si_password.getText());
                
                result = prepare.executeQuery();
                // IF SUCCESSFULLY LOGIN, THEN PROCEED TO ANOTHER FORM WHICH IS OUR MAIN FORM 
                if (result.next()) {
                    // TO GET THE USERNAME THAT USER USED
                    Data.username = result.getString("ten_dang_nhap");
                    Data.role = result.getString("vai_tro");
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Thông báo hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText("Đăng nhập thành công!");
                    alert.showAndWait();
                    
                    // LINK YOUR MAIN FORM
                    Parent root = FXMLLoader.load(getClass().getResource("/mainForm.fxml"));
                    
                    Stage stage = new Stage();
                    Scene scene = new Scene(root);
                    
                    stage.setTitle("Quản Lý Thực Phẩm");
                    stage.setMinWidth(1100);
                    stage.setMinHeight(600);
                    
                    stage.setScene(scene);
                    stage.show();
                    
                    si_loginBtn.getScene().getWindow().hide();
                    
                } else { // IF NOT, THEN THE ERROR MESSAGE WILL APPEAR
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Incorrect Username/Password");
                    alert.showAndWait();
                } 
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
        
    }
    
    public void regBtn() {
        
        if (su_username.getText().isEmpty() || su_password.getText().isEmpty()
                || su_question.getSelectionModel().getSelectedItem() == null
                || su_answer.getText().isEmpty()) {
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Lỗi hệ thống");
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng điền đầy đủ thông tin vào các mục trống!");
            alert.showAndWait();
        } else {
            
            String regData = "INSERT INTO NGUOI_DUNG (ten_dang_nhap, mat_khau, cau_hoi_bao_mat, cau_tra_loi, ngay_tao , vai_tro) "
                    + "VALUES(?,?,?,?,?,?)";
            connect = Database.connectDB();
            
            try {
                // CHECK IF THE USERNAME IS ALREADY RECORDED
                String checkUsername = "SELECT ten_dang_nhap FROM NGUOI_DUNG WHERE ten_dang_nhap = '"
                        + su_username.getText() + "'";
                
                prepare = connect.prepareStatement(checkUsername);
                result = prepare.executeQuery();
                
                if (result.next()) {
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Lỗi hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText(su_username.getText() + " đã được tạo");
                    alert.showAndWait();
                } else if (su_password.getText().length() < 8) {
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Lỗi hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText("mật khẩu phải có trên 8 kí tự");
                    alert.showAndWait();
                } else {
                    prepare = connect.prepareStatement(regData);
                    prepare.setString(1, su_username.getText());
                    prepare.setString(2, su_password.getText());
                    prepare.setString(3, (String) su_question.getSelectionModel().getSelectedItem());
                    prepare.setString(4, su_answer.getText());
                    
                    Date date = new Date();
                    java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                    prepare.setString(5, String.valueOf(sqlDate));
                    prepare.setString(6, "Nhân viên"); // gan vai tro nhan vien luon cho tk moi 
                    prepare.executeUpdate();
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Thông báo hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText("Đã đăng kí thành công!");
                    alert.showAndWait();
                    
                    su_username.setText("");
                    su_password.setText("");
                    su_question.getSelectionModel().clearSelection();
                    su_answer.setText("");
                    
                    TranslateTransition slider = new TranslateTransition();
                    
                    slider.setNode(side_form);
                    slider.setToX(0);
                    slider.setDuration(Duration.seconds(.5));
                    
                    slider.setOnFinished((ActionEvent e) -> {
                        side_alreadyHave.setVisible(false);
                        side_CreateBtn.setVisible(true);
                    });
                    
                    slider.play();
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
    }
    
    private String[] questionList = {"Bạn có phải fan a trâu không?", "Bạn có phải gay không?", "Bạn có thích học Java không?"};
    
    public void regLquestionList() {
        List<String> listQ = new ArrayList<>();
        
        for (String data : questionList) {
            listQ.add(data);
        }
        
        ObservableList listData = FXCollections.observableArrayList(listQ);
        su_question.setItems(listData);
    }
    
    public void switchForgotPass() {
        fp_questionForm.setVisible(true);
        si_loginForm.setVisible(false);
        
        forgotPassQuestionList();
    }
    
    public void proceedBtn() {
        
        if (fp_username.getText().isEmpty() || fp_question.getSelectionModel().getSelectedItem() == null
                || fp_answer.getText().isEmpty()) {
            
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Lỗi hệ thống!");
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng điền đầy đủ thông tin vào các mục trống!");
            alert.showAndWait();
            
        } else {
            
            String selectData = "SELECT ten_dang_nhap, cau_hoi_bao_mat, cau_tra_loi FROM NGUOI_DUNG WHERE ten_dang_nhap = ? AND cau_hoi_bao_mat = ? AND cau_tra_loi = ?";
            connect = Database.connectDB();
            
            try {
                
                prepare = connect.prepareStatement(selectData);
                prepare.setString(1, fp_username.getText());
                prepare.setString(2, (String) fp_question.getSelectionModel().getSelectedItem());
                prepare.setString(3, fp_answer.getText());
                
                result = prepare.executeQuery();
                
                if (result.next()) {
                    np_newPassForm.setVisible(true);
                    fp_questionForm.setVisible(false);
                } else {
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Lỗi hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText("Sai thông tin đănh nhập hoặc mật khẩu");
                    alert.showAndWait();
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
        
    }
    
    public void changePassBtn() {
        // 1. Kiểm tra xem người dùng có để trống ô nào không
        if (np_newPassword.getText().isEmpty() || np_confirmPassword.getText().isEmpty()) {
            alert = new Alert(AlertType.ERROR);
            alert.setTitle("Lỗi hệ thống");
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng điền đầy đủ thông tin vào chỗ trống!");
            alert.showAndWait();
            
        } else {
            // 2. Kiểm tra xem 2 mật khẩu có giống nhau không
            if (np_newPassword.getText().equals(np_confirmPassword.getText())) {
                
                String updatePass = "UPDATE NGUOI_DUNG SET mat_khau = ?, cau_hoi_bao_mat = ?, cau_tra_loi = ? WHERE ten_dang_nhap = ?";
                connect = Database.connectDB();
                
                try {
                    prepare = connect.prepareStatement(updatePass);
                    prepare.setString(1, np_newPassword.getText());
                    prepare.setString(2, (String) fp_question.getSelectionModel().getSelectedItem());
                    prepare.setString(3, fp_answer.getText());
                    prepare.setString(4, fp_username.getText());
                    
                    prepare.executeUpdate();
                    
                    alert = new Alert(AlertType.INFORMATION);
                    alert.setTitle("Thông báo hệ thống");
                    alert.setHeaderText(null);
                    alert.setContentText("Thay đổi mật khẩu thành công!");
                    alert.showAndWait();
                    
                    // Chuyển về màn hình đăng nhập
                    si_loginForm.setVisible(true);
                    np_newPassForm.setVisible(false);

                    // Xóa trắng các ô nhập liệu
                    np_confirmPassword.setText("");
                    np_newPassword.setText("");
                    fp_question.getSelectionModel().clearSelection();
                    fp_answer.setText("");
                    fp_username.setText("");
                    
                } catch (Exception e) {
                    e.printStackTrace();
                    alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Lỗi CSDL");
                    alert.setContentText("Lỗi khi cập nhật mật khẩu: " + e.getMessage());
                    alert.showAndWait();
                }
                
            } else {
                // 3. Nếu 2 mật khẩu không khớp thì hiện bảng báo lỗi
                alert = new Alert(AlertType.ERROR);
                alert.setTitle("Lỗi hệ thống");
                alert.setHeaderText(null);
                alert.setContentText("Mật khẩu nhập lại không khớp. Vui lòng kiểm tra lại!");
                alert.showAndWait();
            }
        }
    }
    
    public void forgotPassQuestionList() {
        
        List<String> listQ = new ArrayList<>();
        
        for (String data : questionList) {
            listQ.add(data);
        }
        
        ObservableList listData = FXCollections.observableArrayList(listQ);
        fp_question.setItems(listData);
        
    }
    
    public void backToLoginForm(){
        si_loginForm.setVisible(true);
        fp_questionForm.setVisible(false);
    }
    
    public void backToQuestionForm(){
        fp_questionForm.setVisible(true);
        np_newPassForm.setVisible(false);
    }
    
    public void switchForm(ActionEvent event) {
        
        TranslateTransition slider = new TranslateTransition();
        
        if (event.getSource() == side_CreateBtn) {
            slider.setNode(side_form);
            slider.setToX(300);
            slider.setDuration(Duration.seconds(.5));
            
            slider.setOnFinished((ActionEvent e) -> {
                side_alreadyHave.setVisible(true);
                side_CreateBtn.setVisible(false);
                
                fp_questionForm.setVisible(false);
                si_loginForm.setVisible(true);
                np_newPassForm.setVisible(false);
                
                regLquestionList();
            });
            
            slider.play();
        } else if (event.getSource() == side_alreadyHave) {
            slider.setNode(side_form);
            slider.setToX(0);
            slider.setDuration(Duration.seconds(.5));
            
            slider.setOnFinished((ActionEvent e) -> {
                side_alreadyHave.setVisible(false);
                side_CreateBtn.setVisible(true);
                
                fp_questionForm.setVisible(false);
                si_loginForm.setVisible(true);
                np_newPassForm.setVisible(false);
            });
            
            slider.play();
        }
        
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        regLquestionList(); // Gọi hàm nạp 3 câu hỏi vào ComboBox
    }
    
}

