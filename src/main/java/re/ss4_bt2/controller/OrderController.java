package re.ss4_bt2.controller;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    static class Order {

        private String orderId;
        private String customerName;
        private String address;
        private String productId;
        private int quantity;

        public Order() {
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {

        // Sinh orderId tự động bằng UUID
        order.setOrderId(UUID.randomUUID().toString());

        return order;
    }
}
/*
 * SO SÁNH POST VÀ PUT
 *
 * 1. POST
 * - Dùng để tạo mới resource.
 * - Server thường tự sinh ID.
 * - Không idempotent:
 *   gửi nhiều lần có thể tạo nhiều dữ liệu mới.
 *
 * Ví dụ:
 * POST /api/v1/orders
 *
 * Gửi 2 lần có thể tạo:
 * - order #101
 * - order #102
 *
 * ------------------------------------------------
 *
 * 2. PUT
 * - Dùng để cập nhật/thay thế toàn bộ resource.
 * - Client thường biết trước ID resource.
 * - Idempotent:
 *   gửi nhiều lần vẫn cho cùng kết quả.
 *
 * Ví dụ:
 * PUT /api/v1/orders/101
 *
 * Gửi 10 lần:
 * -> vẫn chỉ cập nhật order 101.
 *
 * ------------------------------------------------
 *
 * KẾT LUẬN:
 * Đồng nghiệp B đúng.
 *
 * Vì bài toán đang:
 * - tạo mới đơn hàng
 * - server tự sinh orderId
 * - client không biết trước ID
 *
 * => Phải dùng:
 * POST /api/v1/orders
 */
