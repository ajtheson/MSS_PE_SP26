# HƯỚNG DẪN CHẠY VÀ TEST (RUN & TEST GUIDE)

Làm theo các bước sau để khởi chạy 3 microservices trên máy local và test trên Postman.

## 1. Chuẩn bị Cơ sở dữ liệu (Database)
1. Mở SQL Server Management Studio (SSMS) hoặc DataGrip.
2. Đăng nhập bằng quyền sa (`sa` / `sa`).
3. Tạo Database tên là `MSS301_2026_PE`.
4. Mở 3 file scripts txt có sẵn trong đề bài:
   - Chạy lệnh trong file `create_category_table_sql.txt`.
   - Chạy lệnh trong file `create_restaurant_table_sql.txt`.
   - Chạy lệnh trong file `create_foods_table_sql.txt`.
5. Insert tay một vài dòng dữ liệu vào bảng `Category` để có category hợp lệ lúc test. Ví dụ:
   ```sql
   INSERT INTO Category(name) VALUES ('Vietnamese Food');
   INSERT INTO Category(name) VALUES ('Fast Food');
   ```

## 2. Khởi chạy 3 Services
Mở IntelliJ IDEA (Hoặc môi trường IDE tương tự), mở từng thư mục project và chạy file main:
1. Mở và chạy `He194152RestaurantServiceApplication` (Sẽ khởi động trên `localhost:8081`).
2. Mở và chạy `He194152FoodServiceApplication` (Sẽ khởi động trên `localhost:8082`).
3. Mở và chạy `He194152FoodyGatewayApplication` (Sẽ khởi động trên `localhost:8080`).

> **Lưu ý**: Nhìn xuống Terminal/Console log để đảm bảo không project nào báo lỗi đỏ. Gateway phải báo start trên port 8080.

---

## 3. Test các APIs trên Postman
Lúc test, ta sẽ **gọi tất cả API vào cổng của Gateway (`localhost:8080`)**, Gateway sẽ tự chia luồng.

### A. Test Restaurant Service
**1. Tạo mới Restaurant**
- **Method:** `POST`
- **URL:** `http://localhost:8080/api/restaurants`
- **Body (JSON):**
```json
{
    "name": "Pho Cuon Huong Mai",
    "owner": "Nguyen Van A",
    "priceFrom": 50000,
    "priceTo": 150000,
    "phone": "0987654321",
    "address": "123 Ngu Xa",
    "openDate": "2026-03-14T10:00:00Z",
    "status": "ACTIVE",
    "categoryId": 1
}
```

**2. Lấy chi tiết Restaurant**
- **Method:** `GET`
- **URL:** `http://localhost:8080/api/restaurants/1`

**3. Cập nhật (Partial Update)**
- **Method:** `PUT`
- **URL:** `http://localhost:8080/api/restaurants/1`
- **Body (JSON):**
```json
{
    "priceTo": 200000
}
```

**4. Vô hiệu hóa (Deactivate)**
- **Method:** `DELETE`
- **URL:** `http://localhost:8080/api/restaurants/1`

**5. Lấy danh sách (Có phân trang & Filter)**
- **Method:** `GET`
- **URL:** `http://localhost:8080/api/restaurants?page=0&size=5&name=Pho`

---

### B. Test Food Service (Test OpenFeign liên kết chéo)
*Hãy chắc chắn là bạn đã gọi API POST ở trên để tạo thành công ít nhất 1 Restaurant có ID là 1.*

**1. Tạo mới Food**
- **Method:** `POST`
- **URL:** `http://localhost:8080/api/foods`
- **Body (JSON):**
```json
{
    "name": "Pho Cuon",
    "price": 60000,
    "ingredients": "Banh pho, thit bo, rau thom",
    "restaurantId": 1,
    "status": "ACTIVE"
}
```
*Ghi chú: Thử nhập `restaurantId` = 999 (Id không tồn tại) để xem Feign Client bắt lỗi "Department ID is not found" (Lỗi mã 400).*

**2. Lấy chi tiết Food (Kèm chi tiết Restaurant)**
- **Method:** `GET`
- **URL:** `http://localhost:8080/api/foods/1`
- **Mong đợi:** Trong kết quả trả về, bạn sẽ thấy Object `restaurant` chứa toàn bộ chi tiết thông tin của Restaurant ID 1 (Chứng tỏ OpenFeign đã gọi chéo sang cổng 8081 thành công).

**3. Lấy danh sách Food**
- **Method:** `GET`
- **URL:** `http://localhost:8080/api/foods?ingredients=thit bo`
