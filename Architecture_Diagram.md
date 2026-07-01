# Sơ đồ Kiến trúc & Luồng Xử lý Hệ thống (Architecture Diagram)

Tài liệu này mô tả chi tiết kiến trúc 3 lớp (3-Tier Architecture) của Spring Boot và luồng đi của dữ liệu từ Client cho đến Database đối với chức năng **Đăng ký mở tài khoản cơ bản**.

---

## 1. Sơ đồ luồng xử lý chi tiết (Sequence Diagram)

Dưới đây là sơ đồ Mermaid thể hiện luồng đi từ lúc Client gửi yêu cầu cho đến khi nhận được kết quả (thành công hoặc thất bại):

```mermaid
sequenceDiagram
    autonumber
    actor Client as Khách hàng (Client)
    participant Controller as AccountController
    participant Service as AccountServiceImpl
    participant Repo as AccountRepository
    participant DB as Database (H2)
    participant Handler as GlobalExceptionHandler

    Client->>Controller: POST /api/accounts/register (JSON Payload)
    Note over Controller: Xác thực dữ liệu đầu vào (@Valid)<br/>Tên, SĐT, Email, CCCD (12 số)
    
    alt Dữ liệu đầu vào KHÔNG hợp lệ
        Controller-->>Handler: Ném MethodArgumentNotValidException
        Handler-->>Client: Trả về ErrorResponse (HTTP 400 Bad Request)
    else Dữ liệu đầu vào HỢP LỆ
        Controller->>Service: registerAccount(Request DTO)
        
        Note over Service: 1. Kiểm tra trùng lặp thông tin
        Service->>Repo: existsByPhone(), existsByEmail(), existsByCitizenId()
        Repo->>DB: Truy vấn dữ liệu
        DB-->>Repo: Trả về kết quả (true/false)
        Repo-->>Service: Kết quả kiểm tra
        
        alt Thông tin bị trùng lặp (SĐT/Email/CCCD)
            Service-->>Handler: Ném BusinessException
            Handler-->>Client: Trả về ErrorResponse (HTTP 400 Bad Request)
        else Thông tin hợp lệ (Không trùng)
            Note over Service: 2. Tự động sinh số tài khoản duy nhất (10 số)
            loop Kiểm tra trùng lặp số tài khoản
                Service->>Repo: existsByAccountNumber(accountNumber)
                Repo->>DB: Truy vấn số tài khoản
                DB-->>Repo: Trả về true/false
                Repo-->>Service: Kết quả
            end
            
            Note over Service: 3. Tạo Entity Account & set status = PENDING
            Service->>Repo: save(Account Entity)
            Repo->>DB: Lưu trữ xuống Database
            DB-->>Repo: Đã lưu thành công (Trả về ID tự sinh)
            Repo-->>Service: Trả về Entity đã lưu
            
            Note over Service: 4. Map Entity sang Response DTO
            Service-->>Controller: Trả về AccountRegisterResponse DTO
            Controller-->>Client: Trả về Response DTO (HTTP 201 Created)
        end
    end
```

---

## 2. Kiến trúc các thành phần của ứng dụng (Architecture Layers)

Mô hình kiến trúc 3 lớp tiêu chuẩn được áp dụng trong dự án:

```mermaid
graph TD
    Client[Client / Postman / cURL]
    
    subgraph Spring Boot Application
        subgraph Presentation Layer
            Controller[AccountController]
            Validator[CitizenIdValidator]
            Handler[GlobalExceptionHandler]
        end
        
        subgraph Business Logic Layer
            Service[AccountService / AccountServiceImpl]
        end
        
        subgraph Data Access Layer
            Repository[AccountRepository]
            Entity[Account Entity]
        end
    end
    
    subgraph Database Layer
        DB[(H2 Database)]
    end

    Client -->|1. POST Request JSON| Controller
    Controller -->|Validation| Validator
    Controller -->|2. DTO Request| Service
    Service -->|3. Entity| Repository
    Repository -->|4. SQL Schema mapping| Entity
    Repository -->|5. SQL Queries| DB
    
    classDef layer fill:#f9f,stroke:#333,stroke-width:2px;
    classDef client fill:#bbf,stroke:#333,stroke-width:2px;
    classDef db fill:#bfb,stroke:#333,stroke-width:2px;
    
    class Controller,Service,Repository layer;
    class Client client;
    class DB db;
```

### Chi tiết vai trò của các lớp:
1. **Presentation Layer (Lớp hiển thị / Giao tiếp API)**:
   - `AccountController`: Tiếp nhận các HTTP Request, định nghĩa API endpoints và điều hướng dữ liệu.
   - `CitizenIdValidator`: Custom validator đảm bảo định dạng số CCCD đúng 12 chữ số trước khi đi vào xử lý nghiệp vụ.
   - `GlobalExceptionHandler`: Xử lý tập trung tất cả lỗi phát sinh và format kết quả trả về đồng nhất cho Client.
2. **Business Logic Layer (Lớp nghiệp vụ)**:
   - `AccountService` & `AccountServiceImpl`: Trái tim của ứng dụng. Nơi thực hiện kiểm tra các điều kiện nghiệp vụ như trùng lặp thông tin, tự động sinh số tài khoản ngẫu nhiên không trùng lặp, gán trạng thái mở tài khoản mặc định là `PENDING`.
3. **Data Access Layer (Lớp truy cập dữ liệu)**:
   - `AccountRepository`: Giao tiếp trực tiếp với Database thông qua cơ chế ORM (Spring Data JPA).
   - `Account` (Entity): Định nghĩa cấu trúc bảng trong Database.
