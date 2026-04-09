package presentation;

import business.OrderManager;
import model.dto.OrderDTO;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static OrderManager manager = new OrderManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ CỬA HÀNG ===");
            System.out.println("1. Thêm khách hàng (Mới)");
            System.out.println("2. Thêm sản phẩm mới");
            System.out.println("3. Cập nhật thông tin khách hàng");
            System.out.println("4. Tạo đơn hàng mới");
            System.out.println("5. Hiển thị danh sách đơn hàng");
            System.out.println("6. Tìm kiếm đơn hàng theo ID khách hàng");
            System.out.println("0. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addCustomer(); break;
                case "2": addProduct(); break;
                case "3": updateCustomer(); break;
                case "4": createOrder(); break;
                case "5": displayOrders(); break;
                case "6": searchOrders(); break;
                case "0": System.out.println("Tạm biệt!"); return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Lỗi: Không được để trống!");
        }
    }

    private static int inputInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Lỗi: Vui lòng nhập số nguyên!"); }
        }
    }

    private static double inputDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Lỗi: Vui lòng nhập số hợp lệ!"); }
        }
    }

    private static void addCustomer() {
        System.out.println("\n--- THÊM KHÁCH HÀNG ---");
        String name = inputString("Nhập tên KH: ");
        String email = inputString("Nhập Email: ");
        System.out.println(manager.addCustomer(name, email));
    }

    private static void addProduct() {
        System.out.println("\n--- THÊM SẢN PHẨM ---");
        String name = inputString("Nhập tên sản phẩm: ");
        double price = inputDouble("Nhập giá sản phẩm: ");
        System.out.println(manager.addProduct(name, price));
    }

    private static void updateCustomer() {
        System.out.println("\n--- CẬP NHẬT KHÁCH HÀNG ---");
        int id = inputInt("Nhập ID khách hàng: ");
        String name = inputString("Nhập tên mới: ");
        String email = inputString("Nhập email mới: ");
        System.out.println(manager.updateCustomer(id, name, email));
    }

    private static void createOrder() {
        System.out.println("\n--- TẠO ĐƠN HÀNG ---");
        int cusId = inputInt("Nhập ID khách hàng mua: ");
        int prodId = inputInt("Nhập ID sản phẩm cần mua: ");
        int qty = inputInt("Nhập số lượng: ");
        System.out.println(manager.createOrder(cusId, prodId, qty));
    }

    private static void displayOrders() {
        System.out.println("\n--- DANH SÁCH ĐƠN HÀNG ---");
        List<OrderDTO> list = manager.listAllOrders();
        if (list.isEmpty()) System.out.println("Chưa có đơn hàng nào.");
        else for (OrderDTO o : list) System.out.println(o.toString());
    }

    private static void searchOrders() {
        System.out.println("\n--- TÌM KIẾM ĐƠN HÀNG ---");
        int cusId = inputInt("Nhập ID khách hàng: ");
        List<OrderDTO> list = manager.getOrdersByCustomer(cusId);
        if (list.isEmpty()) System.out.println("Khách hàng này chưa có đơn hàng nào.");
        else for (OrderDTO o : list) System.out.println(o.toString());
    }
}