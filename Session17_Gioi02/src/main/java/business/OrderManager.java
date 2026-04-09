package business;

import dao.IOrderDAO;
import dao.OrderDAOImpl;
import model.dto.OrderDTO;
import model.entity.*;
import java.time.LocalDate;
import java.util.List;

public class OrderManager {
    private IOrderDAO dao = new OrderDAOImpl();

    public String addProduct(String name, double price) {
        if (dao.checkProductNameExist(name)) return "Sản phẩm '" + name + "' đã tồn tại!";
        dao.addProduct(new Product(0, name, price));
        return "Thêm sản phẩm thành công!";
    }

    public String addCustomer(String name, String email) {
        if (dao.checkEmailExist(email)) return "Email '" + email + "' đã được đăng ký!";
        dao.addCustomer(new Customer(0, name, email));
        return "Thêm khách hàng thành công!";
    }

    public String updateCustomer(int id, String name, String email) {
        boolean success = dao.updateCustomer(new Customer(id, name, email));
        if (success) return "Cập nhật khách hàng thành công!";
        return "Cập nhật thất bại (Không tìm thấy khách hàng hoặc email bị trùng).";
    }

    // Logic tính tổng tiền: Lấy giá sản phẩm * số lượng
    public String createOrder(int customerId, int productId, int quantity) {
        Product p = dao.getProductById(productId);
        if (p == null) return "Không tìm thấy sản phẩm có ID: " + productId;

        double totalAmount = p.getPrice() * quantity;
        Order newOrder = new Order(0, customerId, LocalDate.now(), totalAmount);

        try {
            dao.createOrder(newOrder);
            return "Tạo đơn hàng thành công! Tổng tiền: " + String.format("%,.0f", totalAmount) + " VNĐ";
        } catch (Exception e) {
            return "Lỗi khi tạo đơn. Vui lòng kiểm tra lại ID khách hàng có tồn tại không.";
        }
    }

    public List<OrderDTO> listAllOrders() {
        return dao.getAllOrders();
    }

    public List<OrderDTO> getOrdersByCustomer(int customerId) {
        return dao.getOrdersByCustomer(customerId);
    }
}