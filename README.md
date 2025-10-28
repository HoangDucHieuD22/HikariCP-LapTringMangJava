# HikariCP – Connection Pooling Demo cho Lập Trình Mạng Java

## 📌 Tổng quan  
Dự án này là một **demo đơn giản** minh họa việc thiết lập và sử dụng connection pooling trong ứng dụng Java backend, sử dụng thư viện HikariCP để tối ưu kết nối tới cơ sở dữ liệu.  
Được phát triển bởi **Hoàng Đức Hiếu** như một phần bài tập lập trình mạng và tối ưu hiệu năng truy cập DB.

## 🧩 Công nghệ & Công cụ sử dụng  
- Ngôn ngữ: **Java**  
- Build tool: **Maven** (`pom.xml`)  
- Connection Pool: HikariCP  
- Cơ sở dữ liệu: MySQL (hoặc tùy chỉnh theo cấu hình)  
- IDE: IntelliJ IDEA, cấu hình thư mục `.idea/` được exclude bởi `.gitignore`  
- Môi trường: để chạy local, yêu cầu MySQL đang chạy và cấu hình kết nối phù hợp.

## 🔍 Vai trò & Hành động chính  
- Thiết lập cấu hình HikariCP trong file `application.properties` hoặc `config` tương đương.  
- Khởi tạo data source bằng HikariConfig/HikariDataSource.  
- Tạo và thực thi các truy vấn mẫu (CRUD) để minh họa việc tận dụng pool:  
  - mở kết nối → thực thi truy vấn → đóng/giải phóng kết nối.  
- So sánh hiệu năng khi sử dụng pool vs không sử dụng (có thể từ log hoặc ghi chú).  
- Đóng gói dự án bằng Maven, cho phép chạy nhanh từ `main()` hoặc `src/main/java`.

## 🗂 Cấu trúc thư mục  
HikariCP-LapTringMangJava/

|— .gitignore

|— pom.xml # cấu hình Maven

|— src/

|— main/

|— java/

|— your/package/…

|— resources/

|— application.properties

|— README.md

bash
Copy code

## 🚀 Hướng dẫn chạy thử  
1. Clone repo:  
   ```bash
   git clone https://github.com/HoangDucHieuD22/HikariCP-LapTringMangJava.git
   cd HikariCP-LapTringMangJava
Cài đặt MySQL và tạo database theo cấu hình trong application.properties.

Chỉnh sửa cấu hình kết nối (username, password, JDBC URL) nếu cần.

Build và chạy ứng dụng:

bash
Copy code
mvn clean install
mvn exec:java -Dexec.mainClass="your.package.MainClass"
hoặc chạy từ IDE.

Quan sát log hoặc output để thấy việc sử dụng kết nối từ pool.

📈 Kết quả & Ghi chú
Ứng dụng chạy ổn định với HikariCP, giảm thiểu overhead mở/đóng kết nối.

Ghi nhận rằng việc sử dụng connection pooling giúp tăng hiệu suất khi có nhiều truy vấn được thực thi tuần tự.

Có thể mở rộng demo này bằng cách sử dụng thread pool, nhiều kết nối đồng thời hoặc benchmark tự động.
