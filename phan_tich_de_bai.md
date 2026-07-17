# PHÂN TÍCH ĐỀ BÀI & CÁC ĐIỂM LƯU Ý QUAN TRỌNG

Tài liệu này tổng hợp các yêu cầu lõi, những cái bẫy và các quy định bắt buộc phải tuân thủ trong đề thi PE môn Microservices với Spring Cloud.

## 1. Yêu Cầu Bắt Buộc (Vi phạm = 0 Điểm)
Đề bài quy định cực kỳ khắt khe về cấu trúc và các framework sử dụng. Nếu không đúng chuẩn, hệ thống chấm điểm tự động có thể đánh rớt ngay lập tức:
- **Tên project:** `[StudentID]RestaurantService`, `[StudentID]FoodService`, `[StudentID]FoodyGateway`. (Ví dụ: `he194152RestaurantService`).
- **Cấu trúc Package:** Phải tuân thủ chuẩn `fu.<studentId>.<servicename>.[module]`. Ví dụ: `fu.he194152.restaurant.controller`. Mã sinh viên ở đây **bắt buộc viết thường**.
- **Cấu hình DB và Port:** 
  - Restaurant Service: Port `8081`
  - Food Service: Port `8082`
  - Gateway: Port `8080`
  - DB URL: `jdbc:sqlserver://localhost:1433;databaseName=MSS301_2026_PE;encrypt=false;`
  - Auth: user `sa`, pass `sa`.
- **Định dạng dữ liệu trả về:** Phải luôn bọc trong cấu trúc chuẩn của `ApiResponse`:
  ```json
  {
    "status": 1,
    "message": "Success",
    "data": { ... }
  }
  ```

## 2. Phân tích chi tiết các Microservices

### A. Restaurant Service (Port 8081)
- **Cơ sở dữ liệu:** Thao tác trên 2 bảng `Category` và `restaurants`. (Lưu ý tên bảng trong SQL là chữ thường `restaurants` thay vì `Restaurant`).
- **Các API:**
  - `POST`: Khi tạo mới phải map khóa ngoại `categoryId`. Kiểm tra lặp tên (Name duplicated).
  - `PUT`: Hỗ trợ Partial Update (chỉ update các field được gửi lên).
  - `DELETE`: KHÔNG xóa record khỏi DB vật lý, mà chỉ cập nhật field `status` thành `'INACTIVE'`.
  - `GET` (List): Hỗ trợ phân trang qua `Pageable`, tìm kiếm chuỗi (LIKE) bằng JPQL theo `name` và `ownerName`.

### B. Food Service (Port 8082)
- **Cơ sở dữ liệu:** Thao tác trên bảng `Foods`. Lưu ý khóa ngoại `restaurant_id` chỉ lưu kiểu số `Long` chứ không cấu hình `@ManyToOne` vì dữ liệu Restaurant nằm ở service khác.
- **Tính năng khó (OpenFeign):**
  - Tại API `GET /api/foods/{id}` và `GET /api/foods` (List), Response DTO bắt buộc trả về một Object `RestaurantDTO` đầy đủ, chứ không chỉ trả về mã ID.
  - **Cách giải quyết:** Bắt buộc sử dụng `spring-cloud-starter-openfeign`. Khởi tạo interface `RestaurantClient` gọi sang cổng 8081 (`GET /api/restaurants/{id}`) để lấy chi tiết nhà hàng rồi parse nó lồng vào `FoodResponseDTO` thông qua ObjectMapper.
  - Phải bật annotation `@EnableFeignClients` tại Main Class.

### C. Foody Gateway (Port 8080)
- **Công nghệ:** Dùng `spring-cloud-starter-gateway-mvc`. 
- **Nhiệm vụ:**
  - Phân luồng API: `/api/restaurants/**` và `/api/categories/**` ném về `localhost:8081`. Đường dẫn `/api/foods/**` ném về `localhost:8082`.
  - Cấu hình Global CORS: Để chặn lỗi khi Frontend React/Angular gọi API. Mở CORS `allowedOriginPatterns("*")` trong `CorsConfig`.

## 3. Các lưu ý & "Bẫy" khác (Traps & Edge Cases)
1. **Datetime Format:** Đề yêu cầu chuẩn **ISO 8601** (VD: `2026-03-14T10:00:00Z`). Bạn phải gài `@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "UTC")` trên các field `Date`.
2. **Xử lý Exception Feign:** Nếu Server 8081 chết, Feign Client gọi sang sẽ tung ra Exception. Bạn cần bọc khối gọi Feign bằng `try-catch` để Food Service không bị chết theo, có thể trả về thông tin Restaurant là `null` hoặc báo lỗi Bad Request tùy yêu cầu nghiệp vụ.
3. **Phân trang (Pagination):** Request params mặc định phải là `page=0` và `size=10`. (Trong JPA, page 0 là trang đầu tiên).
4. **Validation:** Khi tạo mới (`POST`), nếu bị lỗi validation (thiếu trường required), phải văng `status: 2`. Nếu trùng lặp tên, văng `status: 3`. Nếu lỗi Exception không xác định, văng `status: 0`.
