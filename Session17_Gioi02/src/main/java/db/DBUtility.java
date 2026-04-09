package db;

import java.sql.*;

public class DBUtility {
    private static final String URL = "jdbc:postgresql://localhost:5432/QuanLyDonHang";
    private static final String USER = "postgres";
    private static final String PASS = "12345678";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Lỗi kết nối CSDL: ", e);
        }
        return con;
    }

    public static void closeAll(Connection con, PreparedStatement ps, ResultSet rs) {
        if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (ps != null) { try { ps.close(); } catch (SQLException e) { e.printStackTrace(); } }
        if (con != null) { try { con.close(); } catch (SQLException e) { e.printStackTrace(); } }
    }
}