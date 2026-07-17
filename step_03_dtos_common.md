# Bước 3: Tạo các class DTO và Common cho Restaurant Service

## 1. Yêu cầu của đề bài
- Đề bài quy định tạo các gói `dto` và `common` để chứa các Object trung gian (Data Transfer Objects).
- **Quy tắc (R02):** Tất cả response/request đều dùng JSON.
- Phải có wrapper `ApiResponse` chuẩn để gói các kết quả trả về (`status`, `message`, `data`).
- `RestaurantDTO` phải chứa cấu trúc các trường: `restaurantId`, `name`, `owner`, `priceFrom`, `priceTo`, `phone`, `address`, `openDate`, `status`. Tuy nhiên, vì đề yêu cầu `Create Restaurant` với category, ta cần thêm `categoryId` vào DTO để map từ request.
- Quy tắc định dạng ngày tháng **R04**: ISO 8601 (VD: 2026-03-14T10:00:00Z).

## 2. Các công việc đã thực hiện
1. **Package `common`**: Tạo class `ApiResponse.java` chứa cấu trúc `status`, `message`, `data`.
2. **Package `dto`**:
   - `RestaurantDTO.java`: Khai báo các field y hệt đề yêu cầu.
     - Sử dụng annotation `@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "UTC")` ở trường `openDate` để đáp ứng chuẩn ISO 8601 theo Rule R04.
   - `PageDTO.java`: Cấu trúc map 100% với đề (`size`, `page`, `totalPages`, `totalElements`, `first`, `last`, `content`).
   - `CategoryDTO.java`: Chứa `categoryId` và `name` dùng cho response của API `/api/categories`.

## 3. Trạng thái hiện tại
- Phần Schema Response và Request cơ bản đã đầy đủ.
- Sẵn sàng để chuyển sang Bước 4: Viết Service và Controller (Tầng xử lý Business Logic và REST API).
