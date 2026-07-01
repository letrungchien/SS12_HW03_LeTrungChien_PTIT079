# Nhật Ký Tương Tác AI-Assisted Development (AI Interaction Log)

Tài liệu này ghi lại quá trình "ép AI" sửa đổi, cải tiến mã nguồn từ bản sơ khai ban đầu thành mã nguồn hoàn chỉnh chuẩn doanh nghiệp cho chức năng **Đăng ký mở tài khoản cơ bản**. Bạn có thể dùng nội dung này làm cơ sở để chụp ảnh màn hình cho **File 03**.

---

## Vòng Tương Tác 1: Sinh mã nguồn cơ bản từ SRS
- **User Prompt**:
  > "Hãy đóng vai Senior Backend Developer, viết cho tôi API đăng ký tài khoản ngân hàng bằng Spring Boot từ tài liệu SRS. Nhận vào fullName, phone, email, citizenId. Trả về accountId, accountNumber, status. Sử dụng JPA và database H2."
- **AI Phản hồi**:
  Sinh ra cấu trúc cơ bản bao gồm `Account` Entity, `AccountController`, `AccountService` và `AccountRepository`. Tuy nhiên:
  - Chỉ sử dụng các validation cơ bản như `@NotNull` và `@Size`.
  - Chưa xử lý trùng lặp dữ liệu (số điện thoại, email, CCCD).
  - Chưa xử lý ngoại lệ khi validate lỗi, Spring sẽ trả về trang lỗi mặc định (Whitelabel Error Page).

---

## Vòng Tương Tác 2: Ép AI viết Custom Validation cho Citizen ID
- **User Prompt (Ép sửa code)**:
  > "Số CCCD cần validate đúng 12 chữ số. Tôi không muốn dùng regex `@Pattern` trực tiếp trong DTO vì nhìn rối và khó tái sử dụng. Hãy viết một Custom Constraint Annotation tên là `@CitizenId` kết hợp với `CitizenIdValidator` để validate trường này."
- **AI Phản hồi & Sửa đổi**:
  - Tạo mới file annotation [CitizenId.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/validator/CitizenId.java).
  - Tạo mới file class xử lý [CitizenIdValidator.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/validator/CitizenIdValidator.java) kế thừa `ConstraintValidator`.
  - Cập nhật lại [AccountRegisterRequest.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/dto/AccountRegisterRequest.java) để sử dụng `@CitizenId`.

---

## Vòng Tương Tác 3: Ép AI xử lý kiểm tra trùng lặp & ngoại lệ nghiệp vụ
- **User Prompt (Ép sửa code)**:
  > "Hệ thống cần kiểm tra xem Email, Số điện thoại và Số CCCD đã có trong database chưa. Nếu đã có thì không cho đăng ký và phải trả về lỗi nghiệp vụ rõ ràng, chứ không để xảy ra lỗi SQL Constraint từ Database."
- **AI Phản hồi & Sửa đổi**:
  - Bổ sung các phương thức `existsByPhone`, `existsByEmail`, và `existsByCitizenId` vào [AccountRepository.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/repository/AccountRepository.java).
  - Tạo ngoại lệ tự định nghĩa [BusinessException.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/exception/BusinessException.java).
  - Viết logic kiểm tra trong [AccountServiceImpl.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/service/impl/AccountServiceImpl.java): nếu trùng thì ném `BusinessException`.

---

## Vòng Tương Tác 4: Ép AI xây dựng Global Exception Handler trả JSON đẹp mắt
- **User Prompt (Ép sửa code)**:
  > "Hiện tại khi validate dữ liệu đầu vào thất bại (ví dụ: email sai định dạng), Spring Boot ném ra MethodArgumentNotValidException và trả về response rất dài dòng và khó đọc cho Client. Hãy viết một class `@RestControllerAdvice` để bắt toàn bộ các validation exceptions và BusinessException, sau đó map lại thành cấu trúc JSON rõ ràng gồm: timestamp, status, error, message và một map details chứa các trường lỗi cụ thể."
- **AI Phản hồi & Sửa đổi**:
  - Tạo cấu trúc response lỗi [ErrorResponse.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/exception/ErrorResponse.java).
  - Tạo class bắt lỗi tập trung [GlobalExceptionHandler.java](file:///e:/O%20D/AI/Session12/SS12_HW03_LeTrungChien_PTIT079/src/main/java/com/example/bank/exception/GlobalExceptionHandler.java).
  - Định dạng kết quả trả về mã lỗi 400 Bad Request cho cả lỗi validation đầu vào lẫn lỗi trùng lặp nghiệp vụ.
