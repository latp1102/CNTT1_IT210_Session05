package org.example.session05.b2.controller;

import org.example.session05.b2.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DishController {
    private final DishService dishService;

    public DishController(DishService dishRepository) {
        this.dishService = dishRepository;
    }
    @GetMapping("/b2/dishes")
    public String showDishList(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "b2/dish-list";
    }
}
// 1 Cấu trúc đối tượng Dish
//Dish là model đại diện cho một món ăn trong thực đơn.
//Thuộc tính:
// id: Long → mã món ăn
// name: String → tên món
// price: double → giá tiền
// isAvailable: boolean → trạng thái còn hàng
// 2. Sơ đồ luồng Input / Output
//Client Request
//GET /bai2/dishes
// DishController
// DishService
// List<Dish>6
// Model.addAttribute("dishes", list)
//Thymeleaf View (dish-list.html)
//Render HTML cho người dùng
//  3. Quy tắc hiển thị
// Danh sách được lặp bằng th:each
// Nếu isAvailable = true → hiển thị "Còn hàng"
// Nếu isAvailable = false → chữ màu đỏ "Hết hàng"
// Nếu danh sách null hoặc rỗng → hiển thị:
// "Hiện tại nhà hàng đang cập nhật thực đơn, vui lòng quay lại sau"
// 4. Kết luận
//Thymeleaf Standard Dialect cho phép
// Binding dữ liệu Model → View
// Điều kiện hiển thị động
// Kiểm soát giao diện khi dữ liệu rỗng
