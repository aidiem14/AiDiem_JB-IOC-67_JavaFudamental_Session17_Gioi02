package dao;

import db.DBUtility;
import model.dto.OrderDTO;
import model.entity.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements IOrderDAO {

    @Override
    public boolean checkProductNameExist(String name) {
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT id FROM products WHERE name ILIKE ?");
            stmt.setString(1, name);
            rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) { e.printStackTrace(); return false;
        } finally { DBUtility.closeAll(conn, stmt, rs); }
    }

    @Override
    public void addProduct(Product p) {
        Connection conn = null; PreparedStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("INSERT INTO products (name, price) VALUES (?, ?)");
            stmt.setString(1, p.getName());
            stmt.setDouble(2, p.getPrice());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public Product getProductById(int id) {
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM products WHERE id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) return new Product(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"));
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return null;
    }

    @Override
    public void addCustomer(Customer c) {
        Connection conn = null; PreparedStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("INSERT INTO customers (name, email) VALUES (?, ?)");
            stmt.setString(1, c.getName());
            stmt.setString(2, c.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public boolean checkEmailExist(String email) {
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT id FROM customers WHERE email = ?");
            stmt.setString(1, email);
            rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) { e.printStackTrace(); return false;
        } finally { DBUtility.closeAll(conn, stmt, rs); }
    }

    @Override
    public boolean updateCustomer(Customer c) {
        Connection conn = null; PreparedStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("UPDATE customers SET name = ?, email = ? WHERE id = ?");
            stmt.setString(1, c.getName());
            stmt.setString(2, c.getEmail());
            stmt.setInt(3, c.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            // Bắt lỗi trùng email (SQLState 23505 trong PostgreSQL)
            if("23505".equals(e.getSQLState())) System.out.println("Lỗi CSDL: Email này đã được sử dụng bởi người khác!");
            return false;
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public void createOrder(Order order) {
        Connection conn = null; PreparedStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("INSERT INTO orders (customer_id, order_date, total_amount) VALUES (?, ?, ?)");
            stmt.setInt(1, order.getCustomerId());
            stmt.setDate(2, Date.valueOf(order.getOrderDate())); // Convert LocalDate sang SQL Date
            stmt.setDouble(3, order.getTotalAmount());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        List<OrderDTO> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            // JOIN bảng orders và customers để lấy TÊN
            String sql = "SELECT o.id, c.name as customer_name, o.order_date, o.total_amount " +
                    "FROM orders o JOIN customers c ON o.customer_id = c.id ORDER BY o.id ASC";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new OrderDTO(rs.getInt("id"), rs.getString("customer_name"),
                        rs.getDate("order_date").toLocalDate(), rs.getDouble("total_amount")));
            }
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }

    @Override
    public List<OrderDTO> getOrdersByCustomer(int customerId) {
        List<OrderDTO> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            String sql = "SELECT o.id, c.name as customer_name, o.order_date, o.total_amount " +
                    "FROM orders o JOIN customers c ON o.customer_id = c.id WHERE c.id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, customerId);
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new OrderDTO(rs.getInt("id"), rs.getString("customer_name"),
                        rs.getDate("order_date").toLocalDate(), rs.getDouble("total_amount")));
            }
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }
}