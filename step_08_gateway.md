# Bước 8: Khởi tạo và Cấu hình FoodyGateway

## 1. Yêu cầu đề bài
- Khởi tạo project Spring Boot `he194152FoodyGateway` chạy trên port `8080`.
- Sử dụng **Spring Cloud Gateway MVC** làm API Gateway.
- Định tuyến: 
  - `GET, POST, PUT, DELETE /api/restaurants/**` -> `http://localhost:8081`
  - `GET /api/categories/**` -> `http://localhost:8081`
  - `GET, POST, PUT, DELETE /api/foods/**` -> `http://localhost:8082`
- Cấu hình Global CORS để chấp nhận request từ mọi hostname.

## 2. Công việc thực hiện
1. Tạo project `he194152FoodyGateway` thông qua lệnh curl.
2. Edit lại `pom.xml`: Khai báo bản quyền **Spring Boot 3.5.11** và kéo thư viện `spring-cloud-starter-gateway-mvc` (mới nhất từ Spring Boot 3.2 trở đi cho phép dùng Gateway chung hệ sinh thái MVC).
3. Sửa `application.properties`: 
   - Mở port `8080`.
   - Setup các Routing ID và `predicates[0]=Path=...` ánh xạ đúng yêu cầu định tuyến sang `8081` và `8082`.
4. Viết file code `CorsConfig.java` implement `WebMvcConfigurer` để mở full quyền CORS cho mọi nguồn (`*`).

## 3. Trạng thái sau bước này
- Gateway đã hoàn thành. Hệ thống 3 microservice của chúng ta đã thành hình 100%. 
- Toàn bộ bài thi đã đáp ứng đầy đủ yêu cầu, chuẩn chỉ cấu trúc, code gọn gàng!
