package com.restaurant.bai03.controller;

import com.restaurant.bai03.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller("legacyControllerBai1")
public class LegacyController {
    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping(value = "/bai1/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping(value = "/bai1/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }


    @GetMapping(value = "/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(name = "category", required = false, defaultValue = "chay") String category
    ) {
        return "Hiển thị danh sách thực đơn cho loại món: " + category.toUpperCase();
    }

    //    Vị trí của số 5: Trong Cách A (/bai3/orders/5), số 5 nằm trực tiếp trong URI Path (đường dẫn tài nguyên). Ngược lại, trong Cách B (/bai3/orders?id=5), số 5 nằm ở phần Query String (chuỗi truy vấn) ngay sau dấu hỏi chấm ?.
    //Lựa chọn phù hợp: Theo tiêu chuẩn thiết kế RESTful hiện đại, để định danh và lấy ra thông tin của một đối tượng cụ thể duy nhất (như một đơn hàng), Cách A là sự lựa chọn chuẩn xác nhất. Cách B thường chỉ nên dùng khi chúng ta cần lọc, tìm kiếm hoặc phân trang một danh sách (ví dụ: ?status=pending).
    //Kết luận: Nhóm quyết định chọn Cách A kết hợp với @PathVariable.
    @GetMapping(value = "/bai3/orders/{id}")
    @ResponseBody
    public String getOrderDetail(@PathVariable("id") Long id) {
        return "Chi tiết đơn hàng số " + id;
    }

}