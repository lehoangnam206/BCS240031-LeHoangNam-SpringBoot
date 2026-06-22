# BCS240031-LeHoangNam-SpringBoot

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
