package dao;
import model.entity.*;
import model.dto.OrderDTO;
import java.util.List;

public interface IOrderDAO {
    boolean checkProductNameExist(String name);
    void addProduct(Product product);
    Product getProductById(int id);

    void addCustomer(Customer customer);
    boolean checkEmailExist(String email);
    boolean updateCustomer(Customer customer);

    void createOrder(Order order);
    List<OrderDTO> getAllOrders();
    List<OrderDTO> getOrdersByCustomer(int customerId);
}