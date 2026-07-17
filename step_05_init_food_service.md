# Bước 5: Khởi tạo Food Service

## 1. Yêu cầu của đề bài
- Tên project: `<StudentID>FoodService` -> `he194152FoodService`.
- Version: Spring Boot 3.5.11, JDK 21.
- Database chung: `MSS301_2026_PE`, user: `sa`, pass: `sa`.
- **Cấu hình bắt buộc:**
  - `server.port=8082`
  - Vì Service này cần lấy thông tin Restaurant, yêu cầu bắt buộc là phải sử dụng **OpenFeign**. Do đó, project cần dependency `spring-cloud-starter-openfeign`.

## 2. Các công việc đã thực hiện
1. Dùng Spring Initializr tải project template với các gói: `web`, `data-jpa`, `sqlserver`, `validation` và **`cloud-feign`**.
2. Giải nén vào thư mục `he194152FoodService`.
3. Sửa `pom.xml`:
   - Chỉnh về phiên bản `3.5.11`.
   - Giữ nguyên cấu trúc quản lý version của Spring Cloud để OpenFeign hoạt động ổn định.
4. Sửa `application.properties`: 
   - Đổi port thành `8082`.
   - Setup chuỗi kết nối MSSQL y hệt như project 1.

## 3. Trạng thái
- Project Food Service đã sẵn sàng lên khung.
- Sắp tới sẽ là bước tạo các Entities và cấu hình OpenFeign Client để kết nối sang cổng 8081.
