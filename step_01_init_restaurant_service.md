# Bước 1: Khởi tạo Restaurant Service

## 1. Yêu cầu của đề bài
- Tên project: `<StudentID>RestaurantService` -> `he194152RestaurantService`
- Version: Spring Boot 3.5.11, JDK 21
- Package: `fu.he194152.restaurant`
- Database: MS SQL Server (`MSS301_2026_PE`)
- Cấu hình bắt buộc trong `application.properties`:
  - `server.port=8081`
  - URL database, user (`sa`), password (`sa`).

## 2. Các công việc đã thực hiện
1. **Sử dụng Spring Initializr** (thông qua lệnh curl) để tải một project template.
2. **Giải nén project** vào thư mục `he194152RestaurantService`.
3. **Cập nhật `pom.xml`**:
   - Đặt version Spring Boot chuẩn `3.5.11`.
   - Cấu hình các dependencies: `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `mssql-jdbc`.
   - Xóa các test dependencies rác (không tồn tại trong Spring Boot 3.5.11).
4. **Cập nhật `application.properties`**:
   - Khai báo chính xác port `8081` và chuỗi kết nối MS SQL Server theo đề bài yêu cầu.
   - Thêm cấu hình JPA `ddl-auto=none` để Hibernate không tự động tạo lại bảng (bảng sẽ do script SQL tạo).

## 3. Trạng thái sau bước này
- Đã có một project Spring Boot hoàn chỉnh tại `he194152RestaurantService`.
- Sẵn sàng để viết Entity và Repository ở các bước tiếp theo.
