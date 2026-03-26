package com.mycompany.foodmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    public static Connection connectDB() {
        Connection conn = null;
        try {
            // Tên database trên site4now thường là phần đầu của User ID (bỏ đuôi _admin)
            // Nếu chạy báo lỗi sai tên Database, bạn lên lại web site4now check lại đúng cái tên DB nhé.
            String dbURL = "jdbc:sqlserver://sql8006.site4now.net:1433;databaseName=db_ac681b_minh2kk6;encrypt=true;trustServerCertificate=true;";

            String user = "db_ac681b_minh2kk6_admin";
            String pass = "Cntt4k65@";

            conn = DriverManager.getConnection(dbURL, user, pass);
            System.out.println("Kết nối Database thành công rực rỡ!");

        } catch (SQLException e) {
            System.out.println("Lỗi kết nối Database rồi:");
            e.printStackTrace();
        }
        return conn;
    }
}