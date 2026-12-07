# Bài tập Lập trình Web — Spring Boot 3 RESTful API, Swagger 3 & AJAX CRUD

## 1. Thông tin sinh viên & Môn học
- **Sinh viên thực hiện:** Dương Thị Như Ngọc
- **MSSV:** `24110038`
- **Môn học:** Lập trình Web (`WEBPR330479` — HCMUTE)
- **Giảng viên hướng dẫn:** ThS. Nguyễn Hữu Trung

---

## 2. Công nghệ sử dụng & Lộ trình thực hiện
- **Backend:** Java 17+, Spring Boot `3.4.5`, Spring Web, Spring Data JPA, Spring Validation, Lombok, Commons IO `2.11.0`
- **Database:** Microsoft SQL Server (`mssql-jdbc`)
- **API Documentation:** Swagger 3 (`springdoc-openapi-starter-webmvc-ui:2.8.6`)
- **Frontend (Giai đoạn 2):** Thymeleaf / HTML, Bootstrap 5, jQuery `3.6.4` AJAX

### Lộ trình Repository 1
- [x] **Giai đoạn 1 (Mục 2 & Mục 3):** Cấu hình project Spring Boot 3, Entity (`Category`, `Product`), Upload file (`IStorageService`, `FileSystemStorageServiceImpl`), `CategoryAPIController` CRUD, `FileController` phục vụ ảnh và tích hợp Swagger 3.
- [ ] **Giai đoạn 2 (Mục 4):** Hoàn thiện `ProductApiController` và giao diện quản lý `Category` & `Product` bằng AJAX + Bootstrap 5 Modal.

---

## 3. Hướng dẫn cài đặt & Chạy ứng dụng

### Bước 1: Tạo Database trên SQL Server (SSMS)
Mở SQL Server Management Studio (SSMS) và tạo database trống:
```sql
CREATE DATABASE WebPR_SpringBoot_API;
GO
```
*(Bảng `Categories` và `Products` sẽ được Hibernate tự động tạo khi chạy ứng dụng nhờ `spring.jpa.hibernate.ddl-auto=update`.)*

### Bước 2: Cấu hình `src/main/resources/application.properties`
Kiểm tra hoặc điều chỉnh thông tin kết nối SQL Server cho phù hợp với máy chạy:
```properties
server.port=8082

# SQL Server Configuration
spring.datasource.url=jdbc:sqlserver://localhost:56562;databaseName=WebPR_SpringBoot_API;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=Ngocduong@08
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Storage & Multipart File Upload
storage.location=uploads
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# Swagger 3 / OpenAPI
springdoc.swagger-ui.path=/swagger-ui.html
```

### Bước 3: Chạy ứng dụng
```bash
mvn spring-boot:run
```
- **Swagger UI:** `http://localhost:8082/swagger-ui/index.html`
- **OpenAPI Docs JSON:** `http://localhost:8082/v3/api-docs`

---

## 4. Danh sách API Endpoints (Giai đoạn 1)

### `CategoryAPIController` (`/api/category`)
Mọi phản hồi đều được bọc theo chuẩn `vn.iotstar.model.Response(Boolean status, String message, Object body)`.

| Method | Endpoint | Tham số | Mô tả |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/category` | *(Không có)* | Lấy danh sách tất cả `Category` |
| `POST` | `/api/category/getCategory` | `id` (`Long`) | Lấy thông tin chi tiết 1 `Category` theo ID |
| `POST` | `/api/category/addCategory` | `categoryName` (`String`), `icon` (`MultipartFile`, optional) | Thêm mới `Category` và lưu file ảnh (nếu có) |
| `PUT` | `/api/category/updateCategory` | `categoryId` (`Long`), `categoryName` (`String`), `icon` (`MultipartFile`, optional) | Cập nhật `Category` (giữ nguyên `icon` cũ nếu không upload file mới) |
| `DELETE` | `/api/category/deleteCategory` | `categoryId` (`Long`) | Xóa `Category` theo ID và dọn file ảnh liên quan |

### `FileController` (Hiển thị ảnh đã upload)

| Method | Endpoint | Mô tả |
| :--- | :--- | :--- |
| `GET` | `/admin/categories/images/{filename}` | Trả về ảnh `Category` với `Content-Type` tự động và `Content-Disposition: inline` |
| `GET` | `/admin/products/images/{filename}` | Trả về ảnh `Product` với `Content-Type` tự động và `Content-Disposition: inline` |
| `GET` | `/images/{filename}` | Đường dẫn dùng chung để hiển thị ảnh đã upload |

---

## 5. Hình ảnh minh chứng kết quả chạy thực tế

### 5.1. Giao diện Swagger 3 (`/swagger-ui/index.html`)
<img width="1915" height="1095" alt="image" src="https://github.com/user-attachments/assets/edfe8c1e-9dca-4548-aa8d-9ae9f4045b7b" />

### 5.2. Thêm mới Category (`POST /api/category/addCategory`)
<img width="1917" height="1085" alt="image" src="https://github.com/user-attachments/assets/2b5f175d-336a-40ec-9150-f5fed5f707e2" />

### 5.3. Lấy danh sách / Chi tiết Category & Hiển thị ảnh trực tiếp
![Get Category](images/get-category.png)
![View Image](images/view-image.png)

### 5.4. Cập nhật & Xóa Category (`PUT /updateCategory`, `DELETE /deleteCategory`)
![Update Category](images/update-category.png)
![Delete Category](images/delete-category.png)

### 5.5. Giao diện AJAX CRUD Category & Product *(Đang cập nhật ở Giai đoạn 2)*
![AJAX CRUD](images/ajax-crud.png)
