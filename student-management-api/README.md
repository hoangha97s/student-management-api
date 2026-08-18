# Student Management API

REST API quản lý sinh viên (CRUD) được xây dựng bằng **Java & Spring Boot**, minh họa việc thiết kế API theo kiến trúc phân lớp Controller – Service – Repository.

## Công nghệ sử dụng
- Java 17
- Spring Boot 3 (Spring Web, Spring Validation)
- Maven
- REST API (JSON)

## Chức năng chính
- `GET    /api/students`       – Lấy danh sách tất cả sinh viên
- `GET    /api/students/{id}`  – Lấy thông tin 1 sinh viên theo id
- `POST   /api/students`       – Thêm mới sinh viên (có validate dữ liệu đầu vào)
- `PUT    /api/students/{id}`  – Cập nhật thông tin sinh viên
- `DELETE /api/students/{id}`  – Xóa sinh viên

## Kiến trúc project
```
src/main/java/com/hoangha/studentapi
 ├── controller     -> Xử lý HTTP request/response, xử lý lỗi tập trung
 ├── service        -> Xử lý logic nghiệp vụ
 ├── repository     -> Lưu trữ dữ liệu (in-memory, dễ thay thế bằng JPA + MySQL)
 └── model          -> Định nghĩa entity Student
```

## Điểm nổi bật
- Áp dụng **Dependency Injection** (Spring `@Autowired`) giữa các layer.
- Validate dữ liệu đầu vào bằng `jakarta.validation` (`@NotBlank`, `@Email`, `@DecimalMin/Max`).
- Xử lý lỗi tập trung với `@RestControllerAdvice` (trả về JSON lỗi rõ ràng, đúng HTTP status).
- Thiết kế theo chuẩn RESTful, dễ mở rộng để tích hợp Database (JPA/Hibernate) sau này.

## Cách chạy project
```bash
mvn spring-boot:run
```
API sẽ chạy tại: `http://localhost:8080/api/students`

## Hướng phát triển tiếp theo
- Kết nối cơ sở dữ liệu thực (MySQL/PostgreSQL) qua Spring Data JPA.
- Viết Unit Test với JUnit & Mockito.
- Thêm phân trang (pagination) và tìm kiếm sinh viên theo tên/chuyên ngành.
