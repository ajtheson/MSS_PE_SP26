# Bước 2: Tạo Entities và Repositories cho Restaurant Service

## 1. Yêu cầu phân tích từ DB
Dựa theo các file sql (`create_category_table_sql.txt` và `create_restaurant_table_sql.txt`):
- Bảng `Category`: có `category_id` (PK, tự tăng), `name` (unique).
- Bảng `restaurants`: có `restaurant_id` (PK, tự tăng), `address`, `open_date`, `name` (unique), `owner_name`, `phone`, `price_from`, `price_to`, `status`, `category_id` (FK trỏ tới Category).

## 2. Các công việc đã thực hiện
1. **Tạo package `entity` và 2 class `Category`, `Restaurant`**:
   - Sử dụng `@Entity` và `@Table` để ánh xạ chính xác với tên bảng.
   - Các field dùng `@Column` map đúng tên và cấu hình (unique, length, nullable).
   - Thiết lập `@ManyToOne` từ `Restaurant` sang `Category` thông qua cột khóa ngoại `category_id`.
   - Sử dụng `@GeneratedValue(strategy = GenerationType.IDENTITY)` cho các khóa chính vì database đang set là Identity.

2. **Tạo package `repository` và 2 interface**:
   - `CategoryRepository` kế thừa `JpaRepository<Category, Long>`.
   - `RestaurantRepository` kế thừa `JpaRepository<Restaurant, Long>`.
   - Thêm phương thức tìm kiếm linh hoạt với JPQL trong `RestaurantRepository` (filter bằng name và ownerName, không phân biệt hoa thường - `IgnoreCase`, kết hợp phân trang `Pageable`).

## 3. Trạng thái sau bước này
- Đã sẵn sàng thao tác với Database qua tầng Data Access.
- Cấu trúc mapping chuẩn xác với yêu cầu của đề.
