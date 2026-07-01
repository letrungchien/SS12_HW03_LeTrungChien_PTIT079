# Hướng dẫn Chạy và Kiểm thử API Đăng ký Mở tài khoản Cơ bản

Dự án này là mã nguồn API Spring Boot thực tế cho chức năng **"Đăng ký mở tài khoản cơ bản"** được xây dựng dựa trên đặc tả SRS.

---

## 1. Yêu cầu Hệ thống
Để chạy dự án này, bạn cần cài đặt:
- **Java Development Kit (JDK)**: Phiên bản 17 trở lên.
- **Maven**: Phiên bản 3.6 trở lên (hoặc sử dụng Maven wrapper đi kèm).

---

## 2. Cách Khởi chạy Dự án

Mở terminal (CMD hoặc PowerShell hoặc Git Bash) tại thư mục chứa dự án và chạy lệnh sau để khởi động Spring Boot:

```bash
mvn spring-boot:run
```

Sau khi ứng dụng khởi động thành công, bạn sẽ thấy log thông báo cổng chạy mặc định là **8080**:
`Tomcat started on port 8080 (http) with context path ''`

---

## 3. Kiểm thử API (API Testing)

Endpoint đăng ký tài khoản:
- **URL**: `http://localhost:8080/api/accounts/register`
- **Method**: `POST`
- **Content-Type**: `application/json`

Dưới đây là các kịch bản kiểm thử mẫu sử dụng **cURL** (cho Git Bash/macOS/Linux) hoặc **PowerShell** (cho Windows):

### Kịch bản 1: Đăng ký thành công (Dữ liệu hợp lệ)

#### cURL
```bash
curl -X POST http://localhost:8080/api/accounts/register \
-H "Content-Type: application/json" \
-d '{
  "fullName": "Le Trung Chien",
  "phone": "0987654321",
  "email": "chien.le@example.com",
  "citizenId": "012345678912"
}'
```

#### PowerShell
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/accounts/register" `
  -Method Post `
  -Headers @{"Content-Type"="application/json"} `
  -Body '{
    "fullName": "Le Trung Chien",
    "phone": "0987654321",
    "email": "chien.le@example.com",
    "citizenId": "012345678912"
  }' | Format-List
```

#### Kết quả kỳ vọng (HTTP 201 Created):
```json
{
  "accountId": 1,
  "accountNumber": "9382718274",
  "status": "PENDING"
}
```

---

### Kịch bản 2: Đăng ký thất bại do Lỗi Validation đầu vào (Thiếu thông tin / Định dạng sai)

Gửi request trống hoặc định dạng sai số CCCD (chỉ có 11 chữ số hoặc chứa chữ cái), số điện thoại không đúng đầu số Việt Nam.

#### cURL
```bash
curl -X POST http://localhost:8080/api/accounts/register \
-H "Content-Type: application/json" \
-d '{
  "fullName": "",
  "phone": "12345",
  "email": "invalid-email",
  "citizenId": "123456789"
}'
```

#### PowerShell
```powershell
try {
  Invoke-RestMethod -Uri "http://localhost:8080/api/accounts/register" `
    -Method Post `
    -Headers @{"Content-Type"="application/json"} `
    -Body '{
      "fullName": "",
      "phone": "12345",
      "email": "invalid-email",
      "citizenId": "123456789"
    }'
} catch {
  $_.Exception.Response.GetResponseStream() | ForEach-Object { 
    (New-Object System.IO.StreamReader($_)).ReadToEnd() 
  }
}
```

#### Kết quả kỳ vọng (HTTP 400 Bad Request):
```json
{
  "timestamp": "2026-07-01T20:50:00.1234567",
  "status": 400,
  "error": "Bad Request",
  "message": "Dữ liệu đầu vào không hợp lệ. Vui lòng kiểm tra lại.",
  "details": {
    "fullName": "Họ và tên không được để trống.",
    "phone": "Số điện thoại không đúng định dạng Việt Nam (ví dụ: 0912345678 hoặc +84912345678).",
    "email": "Địa chỉ email không đúng định dạng (ví dụ: example@domain.com).",
    "citizenId": "Số CCCD không hợp lệ. Phải bao gồm đúng 12 chữ số."
  }
}
```

---

### Kịch bản 3: Đăng ký thất bại do Trùng lặp thông tin nghiệp vụ (SĐT / Email / CCCD đã tồn tại)

Sau khi đăng ký thành công tài khoản ở **Kịch bản 1**, hãy gửi lại chính xác Request đó một lần nữa.

#### cURL
```bash
curl -X POST http://localhost:8080/api/accounts/register \
-H "Content-Type: application/json" \
-d '{
  "fullName": "Le Trung Chien",
  "phone": "0987654321",
  "email": "chien.le@example.com",
  "citizenId": "012345678912"
}'
```

#### PowerShell
```powershell
try {
  Invoke-RestMethod -Uri "http://localhost:8080/api/accounts/register" `
    -Method Post `
    -Headers @{"Content-Type"="application/json"} `
    -Body '{
      "fullName": "Le Trung Chien",
      "phone": "0987654321",
      "email": "chien.le@example.com",
      "citizenId": "012345678912"
    }'
} catch {
  $_.Exception.Response.GetResponseStream() | ForEach-Object { 
    (New-Object System.IO.StreamReader($_)).ReadToEnd() 
  }
}
```

#### Kết quả kỳ vọng (HTTP 400 Bad Request):
```json
{
  "timestamp": "2026-07-01T20:55:00.789123",
  "status": 400,
  "error": "Bad Request",
  "message": "Số điện thoại này đã được sử dụng để đăng ký tài khoản.",
  "details": null
}
```

---

## 4. Kiểm tra Cơ sở dữ liệu qua H2 Web Console
Hệ thống sử dụng cơ sở dữ liệu in-memory H2. Bạn có thể xem trực quan bảng dữ liệu từ trình duyệt:
1. Truy cập: `http://localhost:8080/h2-console`
2. Nhập các thông tin cấu hình:
   - **Driver Class**: `org.h2.Driver`
   - **JDBC URL**: `jdbc:h2:mem:bankdb`
   - **User Name**: `sa`
   - **Password**: (để trống)
3. Nhấp nút **Connect**.
4. Bạn có thể chạy truy vấn SQL kiểm thử dữ liệu: `SELECT * FROM ACCOUNTS;`
