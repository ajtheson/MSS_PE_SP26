# Bước 6: Khởi tạo Data Access Layer và OpenFeign cho Food Service

## 1. Yêu cầu của đề bài
- Hệ thống Food Service cần lưu dữ liệu món ăn trong DB `Foods`.
- Tuy nhiên, API chi tiết món ăn yêu cầu trả về chi tiết thông tin của Restaurant (`RestaurantDTO`) thay vì chỉ `restaurantId`. Vì vậy, bắt buộc phải gọi API nội bộ bằng HTTP/OpenFeign sang cổng 8081 của Restaurant Service.
- Các DTO: `FoodDTO` (cho request đầu vào/ra cơ bản), `FoodResponseDTO` (chứa `RestaurantDTO` theo đúng schema mẫu).

## 2. Công việc thực hiện
1. **Entity `Food` và Repository `FoodRepository`**: 
   - Mapping tương ứng với bảng `Foods`. Đặc biệt lưu ý cột `ingredient` trong bảng DB được thiết kế map vào property `ingredients`. 
   - Bảng này chỉ lưu `restaurant_id` dạng `Long` do dữ liệu rớt vào Microservice khác, không dùng `@ManyToOne`.
   - Viết câu query `findByNameAndIngredientsContainingIgnoreCase` để hỗ trợ API search.
2. **Tạo DTOs**: 
   - `ApiResponse` và `PageDTO` (tái sử dụng cấu trúc chuẩn).
   - `RestaurantDTO` (tái tạo object tương đương để hứng dữ liệu từ Service 8081).
   - `FoodDTO`, `FoodResponseDTO`.
3. **OpenFeign Client (`RestaurantClient`)**:
   - Sử dụng `@FeignClient` gọi trực tiếp sang `http://localhost:8081`.
   - Cấu hình API `GET /api/restaurants/{restaurantId}` để móc dữ liệu trả về `ApiResponse` (bên trong `data` sẽ chứa `RestaurantDTO`).

## 3. Trạng thái sau bước này
- Đã hoàn tất tầng giao tiếp với Database và kết nối chéo giữa 2 Microservices.
- Chuẩn bị bước vào viết Logic Service cho Food Service.
