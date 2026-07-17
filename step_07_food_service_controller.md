# Bước 7: Khởi tạo Service và Controller cho Food Service

## 1. Các vấn đề nghiệp vụ được giải quyết
- Đảm bảo logic tạo món ăn (`createFood`) phải kiểm tra `restaurantId` hợp lệ thông qua việc gọi chéo API của `Restaurant Service` (OpenFeign).
- Áp dụng `ObjectMapper` của thư viện Jackson để parse linh hoạt Object `data` trả về từ `ApiResponse` của Feign Client thành model `RestaurantDTO`, sau đó lồng nó vào `FoodResponseDTO` để trả về cho người dùng (Thỏa mãn yêu cầu API Get Food Detail & Get Food List).
- Xử lý các HTTP Status theo đúng kịch bản đề bài (201 Created, 200 OK, 400 Bad Request cho Validation và Not Found).

## 2. Chi tiết các module
1. **`FoodService` & `FoodServiceImpl`**:
   - `mapToFoodDTO`: Mapping trả ra khi Create/Update.
   - `mapToFoodResponseDTO`: Mapping đặc biệt có nhúng FeignClient gọi sang `:8081` để parse object `RestaurantDTO` đính kèm theo. Xử lý triệt để NullPointerException nếu Feign gọi sang bị lỗi hoặc ngắt kết nối.
   - Các API CRUD `createFood`, `updateFood`, `getFoodDetail`, `deactivateFood`, `getFoodList` đã wrap output bằng `ApiResponse`.
2. **`FoodController`**:
   - Nhận mapping path `/api/foods`.
   - Điều hướng Data Request / Path Variables vào Service. Trả ra chuẩn HTTP Code ứng với trường `status` nhận được từ service (`1` -> 2xx, `2` / `4` -> 400).

## 3. Trạng thái sau bước này
- Đã hoàn tất lập trình Food Service (Project số 2).
- Mọi logic giao tiếp nội bộ đã được xây dựng và an toàn.
