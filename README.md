# BCS240031-LeHoangNam-SpringBoot

## video thuyết trình: https://drive.google.com/drive/folders/1Q-BTErtTyUgunp5UR-b1qZtofkG0dSqK?usp=drive_link

## Giới thiệu bài làm

Đây là bài thực hành Java Spring Boot với chủ đề **Quản lý sinh viên cơ bản**.

Project được xây dựng bằng Spring Boot và sử dụng các dependency chính:

- Spring Web
- Thymeleaf
- Spring Boot DevTools

Bài làm gồm các chức năng chính:

- Tạo project Spring Boot tên `StudentManagement`
- Tạo `HomeController` để xử lý các đường dẫn cơ bản
- Tạo `ProductController` để nhận tham số từ URL
- Tạo class `Student` để lưu thông tin sinh viên
- Tạo `StudentController` để truyền dữ liệu sinh viên sang View
- Sử dụng Thymeleaf để hiển thị thông tin sinh viên trên giao diện HTML

## Cấu trúc chính của project

```text
src/main/java/com/example/studentmanagement
├── StudentManagementApplication.java
├── controller
│   ├── HomeController.java
│   ├── ProductController.java
│   └── StudentController.java
└── model
    └── Student.java

src/main/resources
├── application.properties
└── templates
    └── student
        └── info.html



## Giải thích luồng hoạt động

Khi người dùng nhập URL trên trình duyệt, request sẽ được gửi đến ứng dụng Spring Boot đang chạy ở port `8080`.

Spring Boot sẽ tiếp nhận request, tìm controller phù hợp với đường dẫn, gọi method xử lý tương ứng, sau đó trả kết quả về trình duyệt.

Luồng xử lý tổng quát:
```text
Browser
-> Gửi request đến localhost:8080
-> Spring Boot nhận request
-> Controller xử lý request
-> Trả dữ liệu dạng text hoặc View HTML
-> Browser hiển thị kết quả

