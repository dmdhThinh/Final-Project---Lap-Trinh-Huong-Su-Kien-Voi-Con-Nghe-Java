package connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/QuanLyBanVePhim";
    private static final String JDBC_USERNAME = "root";
    private static final String JDBC_PASSWORD = "123456";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            connection = DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);
            System.out.println("Kết nối tới MySQL thành công!");
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy driver JDBC.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối tới cơ sở dữ liệu.");
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Đóng kết nối thành công.");
            } catch (SQLException e) {
                System.err.println("Lỗi khi đóng kết nối.");
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        // Test the connection
        Connection connection = getConnection();
        closeConnection(connection);
    }
}
