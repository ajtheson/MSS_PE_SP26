# Bước 4: Tạo Service và Controller cho Restaurant Service

## 1. Yêu cầu của đề bài
- Cần phát triển 6 API Endpoints:
  - `POST /api/restaurants` (Create)
  - `PUT /api/restaurants/{id}` (Update - Partial)
  - `GET /api/restaurants/{id}` (Get Detail)
  - `DELETE /api/restaurants/{id}` (Deactivate)
  - `GET /api/restaurants` (List + Search)
  - `GET /api/categories` (List Categories)
- Các HTTP Status Code phải tuân thủ chuẩn:
  - 201 cho Created
  - 200 cho Success (Update, Get, Delete)
  - 400 cho Bad Request (Validation failed, Duplicate, Not found)
  - 500 cho Lỗi hệ thống.
- Cấu trúc Response luôn phải là JSON trả về định dạng `ApiResponse` ở body.

## 2. Các công việc đã thực hiện
1. **Tầng Service (`RestaurantService`, `CategoryService` và `Impl`)**:
   - Viết các Interface quy định function.
   - Viết class `Impl` xử lý business logic:
     - Check validate, check duplicate Name, check exist Category khi tạo/update.
     - `deactivateRestaurant`: cập nhật trường `status = "INACTIVE"` thay vì delete row.
     - `getRestaurantList` & `getCategoriesList`: dùng `PageRequest.of(page, size)` kết hợp custom query trong Repository để filter bằng `name`, `ownerName`, sau đó gói kết quả trả ra bằng cấu trúc `PageDTO` chuẩn form đề bài.
2. **Tầng Controller (`RestaurantController`, `CategoryController`)**:
   - Cấu hình `@RestController` và `@RequestMapping` chuẩn URI.
   - Sử dụng `@RequestParam` (cho `page`, `size`, filter) và `@RequestBody` cho truyền DTO.
   - Xử lý check condition status (1, 2, 3, 4, 0) từ service để map ra chính xác `ResponseEntity<ApiResponse>` kèm `HttpStatus` theo yêu cầu (201, 200, 400, 500).

## 3. Trạng thái sau bước này
- **Restaurant Service** đã hoàn thiện 100% mã nguồn theo yêu cầu của đề.
- Sẵn sàng build và test.
