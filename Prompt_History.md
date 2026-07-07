# CÁC PROMPT ĐÃ SỬ DỤNG TRONG PHIÊN LÀM VIỆC (SESSION PROMPTS)

Tài liệu này tổng hợp lại các Prompt (lệnh yêu cầu) được sử dụng để hướng dẫn AI thực hiện các công việc trong phiên làm việc này, bao gồm: đảo ngược mã nguồn để tạo tài liệu SRS, thiết kế phân hệ tất toán sổ tiết kiệm từ hình ảnh, cập nhật SRS sau khi code xong, và tổng hợp tệp lưu trữ prompt.

---

## 1. Prompt Đặc tả Yêu cầu Phần mềm (SRS Generation Prompt)

**Mục đích:** Sử dụng để đảo ngược mã nguồn hiện tại của dự án và sinh ra tài liệu Đặc tả Yêu cầu Phần mềm (SRS) chuẩn chỉnh theo định dạng ISO/IEC/IEEE 29148 bằng tiếng Việt.

```markdown
# VAI TRÒ
Bạn là một Chuyên viên Phân tích Nghiệp vụ Cao cấp (Senior Business Analyst), Kiến trúc sư Phần mềm (Software Architect), Nhà phân tích Hệ thống (System Analyst) và Chuyên viên Viết tài liệu Kỹ thuật (Technical Writer) với hơn 15 năm kinh nghiệm.

Nhiệm vụ của bạn là đảo ngược mã nguồn của hệ thống hiện tại để tạo ra một tài liệu Đặc tả Yêu cầu Phần mềm (SRS - Software Requirements Specification) chuyên nghiệp tuân theo tiêu chuẩn ISO/IEC/IEEE 29148.

Hãy giả định rằng hệ thống chưa có tài liệu từ trước. Chỉ suy luận logic nghiệp vụ từ mã nguồn hiện tại. Không tự sáng tạo ra các yêu cầu mà không có mã nguồn thực tế hỗ trợ.

---

# MỤC TIÊU
Phân tích toàn bộ mã nguồn của dự án và tạo ra một tài liệu SRS toàn diện để phục vụ cho các đối tượng:
- Business Analysts / Product Owners
- Developers / Architects
- QA / QC Engineers
- Project Managers / Maintenance Teams

Tài liệu SRS phải tập trung mô tả hệ thống làm CÁI GÌ (WHAT) thay vì cài đặt code NHƯ THẾ NÀO (HOW).

---

# ĐỊNH DẠNG ĐẦU RA
Tạo ra tệp tin `srs.md` bằng TIẾNG VIỆT có cấu trúc gồm các phần sau:

# 1. Thông tin Tài liệu (Document Information)
- Tên dự án, Phiên bản, Ngày phát hành, Tác giả (AI), Lịch sử thay đổi.

# 2. Giới thiệu (Introduction)
- Mục đích, Phạm vi, Đối tượng hướng đến, Định nghĩa & Từ viết tắt, Tài liệu tham khảo.

# 3. Tổng quan Sản phẩm (Product Overview)
- Bối cảnh sản phẩm, Các tính năng chính, Nhóm người dùng, Môi trường hoạt động, Ràng buộc, Giả định, Sự phụ thuộc.

# 4. Kiến trúc Hệ thống (System Architecture Overview)
- Phân tầng kiến trúc, Các thành phần chính, Biểu đồ tương tác (sử dụng Mermaid diagram).

# 5. Yêu cầu Chức năng (Functional Requirements)
- Liệt kê các chức năng tìm thấy dưới dạng ID: FR-001, FR-002...
- Gồm: Tên chức năng, Mô tả, Tác nhân, Điều kiện tiên quyết, Tác nhân kích hoạt, Luồng xử lý chính, Luồng thay thế/ngoại lệ, Điều kiện sau, Quy tắc nghiệp vụ, Tiêu chí nghiệm thu.

# 6. Vai trò & Quyền hạn (User Roles & Permissions)
- Mô tả các vai trò và bảng ma trận quyền hạn (Permission Matrix).

# 7. Đặc tả API (API Specification)
- Đặc tả chi tiết từng Endpoint: URL, Phương thức, Mục đích, Xác thực, Request body, Response body, Quy tắc Validation, Các mã lỗi.

# 8. Đặc tả Cơ sở dữ liệu (Database Specification)
- Đặc tả bảng, Các cột, Kiểu dữ liệu, Khóa chính/Khóa ngoại, Ràng buộc, Chỉ mục, Biểu đồ ER Diagram (sử dụng Mermaid).

# 9. Quy tắc Nghiệp vụ (Business Rules)
- Liệt kê và đánh mã các quy tắc nghiệp vụ tìm thấy (BR-001, BR-002...).

# 10. Yêu cầu Phi chức năng (Non-functional Requirements)
- Hiệu năng, Bảo mật, Khả năng mở rộng, Khả dụng, Độ tin cậy, Khả năng bảo trì, Ghi log...

# 11. Giao tiếp Bên ngoài (External Interfaces)
- Tích hợp cổng thanh toán, Email, SMS, OAuth, File Storage, Message Queue...

# 12. Xử lý Lỗi (Error Handling)
- Cách hệ thống xử lý lỗi Validation, Xác thực, Phân quyền, Lỗi nghiệp vụ, Lỗi hệ thống.

# 13. Yêu cầu Bảo mật (Security Requirements)
- Mã hóa mật khẩu, Quản lý Token JWT, Quản lý Khóa bí mật (Secrets), Đánh giá rủi ro bảo mật (OWASP).

# 14. Cấu hình (Configuration)
- Biến môi trường, Tệp cấu hình (application.properties), Feature Flags.

# 15. Ghi log & Giám sát (Logging & Monitoring)

# 16. Triển khai (Deployment)
- Kiến trúc triển khai, Môi trường runtime, Gradle build, Docker/Containers, CI/CD.

# 17. Ma trận Truy vết (Traceability Matrix)
- Ánh xạ giữa: Module code -> Yêu cầu, API -> Yêu cầu, Database -> Yêu cầu.

# 18. Rủi ro & Nợ kỹ thuật (Risks & Technical Debt)
- Các giá trị hardcoded, Lập trình trùng lặp, Lỗ hổng bảo mật, Code smells, Lỗi logic trong code.

# 19. Đề xuất Cải tiến (Suggested Improvements)
- Chia nhóm ưu tiên: Cao, Trung bình, Thấp.

---

# PHONG CÁCH VIẾT
- Chuyên nghiệp, kỹ thuật, rõ ràng, sử dụng Markdown và Mermaid.
- Không đưa các đoạn code cụ thể vào tài liệu, hãy mô tả khái niệm và nghiệp vụ.
- Tạo ra file srs.md và ghi tiếng việt vào.
```

---

## 2. Prompt Thiết kế và Triển khai Mã nguồn (Feature Implementation Prompt)

**Mục đích:** Sử dụng để hướng dẫn AI lập trình thêm tính năng "Mở và Tất toán sổ tiết kiệm" dựa trên yêu cầu thiết kế từ hình ảnh phác thảo nhiệm vụ (`anh1.png` và `anh2.png`).

```markdown
# YÊU CẦU PHÁT TRIỂN DỰ ÁN - PHÂN HỆ SỔ TIẾT KIỆM (TERM DEPOSIT)

Hãy triển khai tính năng mở và tất toán sổ tiết kiệm vào dự án Core Banking hiện tại dựa trên các đặc tả nghiệp vụ sau:

### 1. Thiết kế Thực thể Sổ tiết kiệm (`TermDeposit`)
- **Các trường dữ liệu cần thiết:** 
  - Tiền gốc (`principal` kiểu `BigDecimal`).
  - Lãi suất gửi (`interestRate` kiểu `BigDecimal`, tính theo tỷ lệ %/năm, ví dụ: 5.5).
  - Ngày gửi (`depositDate` kiểu `LocalDate`).
  - Ngày đáo hạn (`maturityDate` kiểu `LocalDate`).
  - Kỳ hạn gửi (`termMonths` kiểu `Integer`).
  - Trạng thái sổ (`status` có thể là `ACTIVE` hoặc `SETTLED`).
  - Liên kết với tài khoản thanh toán gốc (`BankAccount` kiểu `ManyToOne`).

### 2. Thuật toán Tính toán Tiền lãi Tất toán (ChronoUnit.DAYS)
- Sử dụng thư viện `java.time.LocalDate` để tính toán số ngày gửi thực tế giữa Ngày gửi (`depositDate`) và Ngày tất toán thực tế (`settlementDate`).
- Năm cơ sở tính toán được quy chuẩn mặc định là `365 ngày/năm`.
- **Logic rẽ nhánh lãi suất:**
  - **Tất toán đúng hạn hoặc muộn hạn (Ngày tất toán >= Ngày đáo hạn):**
    - Khách hàng được hưởng nguyên lãi suất kỳ hạn cam kết ban đầu cho khoảng thời gian gửi cam kết gốc:
      `Lãi trong hạn = Gốc * (Lãi suất kỳ hạn / 100) * (Số ngày trong hạn / 365)`
    - Phần ngày vượt quá hạn (quá hạn) được tính lãi suất bổ sung theo lãi suất không kỳ hạn mặc định là `0.1%/năm`:
      `Lãi quá hạn = Gốc * (0.001) * (Số ngày quá hạn / 365)`
    - Tổng tiền lãi = Lãi trong hạn + Lãi quá hạn.
  - **Tất toán trước ngày đáo hạn (dù chỉ trước 1 ngày):**
    - Toàn bộ số tiền gốc gửi sẽ bị phạt tính lại lãi suất theo lãi suất không kỳ hạn mặc định là `0.1%/năm` cho toàn bộ số ngày thực tế gửi:
      `Tiền lãi = Gốc * (0.001) * (Số ngày thực tế gửi / 365)`

### 3. Logic luồng Nghiệp vụ & Khấu trừ Số dư
- **Mở sổ tiết kiệm (`open`):**
  - Nhận yêu cầu chứa tài khoản thanh toán nguồn, số tiền gửi, và kỳ hạn (1 tháng, 6 tháng, 12 tháng).
  - Kiểm tra số dư tài khoản thanh toán khả dụng. Nếu không đủ ném lỗi 400 Bad Request.
  - Thực hiện trừ số tiền gốc từ số dư của tài khoản thanh toán.
  - Tính ngày đáo hạn tự động dựa trên ngày gửi và kỳ hạn. Gán lãi suất theo kỳ hạn nếu Client để trống (1 tháng -> 3.0%, 6 tháng -> 4.5%, 12 tháng -> 5.5%).
  - Lưu bản ghi sổ tiết kiệm với trạng thái `ACTIVE`.
- **Tất toán sổ tiết kiệm (`settle`):**
  - Nhận mã ID sổ tiết kiệm cần tất toán và ngày tất toán thực tế (tùy chọn).
  - Kiểm tra trạng thái sổ: **Nếu sổ đã tất toán từ trước, ném ra ngoại lệ và trả về mã lỗi 400 Bad Request kèm thông báo: "Sổ tiết kiệm đã được tất toán trước đó"**.
  - Tính gốc và lãi thực tế nhận về dựa trên thuật toán tính lãi rẽ nhánh.
  - Thực hiện cộng trả tổng số tiền nhận về (gốc + lãi) vào tài khoản thanh toán nguồn.
  - Cập nhật thông tin sổ: chuyển trạng thái sang `SETTLED`, ghi nhận ngày tất toán thực tế, lãi đã tích lũy và tổng số tiền trả về.

### 4. Viết Kiểm thử tự động (Unit Test)
- Xây dựng bộ test JUnit 5 Mockito bọc các kịch bản kiểm thử:
  - Mở sổ thành công và trừ tiền tài khoản thanh toán.
  - Chặn mở sổ nếu tài khoản thanh toán không đủ số dư.
  - Tất toán trước hạn đúng công thức lãi không kỳ hạn 0.1%/năm.
  - Tất toán đúng hạn / quá hạn đúng tỷ lệ lãi suất cam kết + quá hạn không kỳ hạn.
  - Ngăn chặn tất toán lần 2 trên cùng một sổ tiết kiệm (kiểm tra ngoại lệ lỗi 400).
```

---

## 3. Prompt Cập nhật Tài liệu SRS (SRS Document Update Prompt)

**Mục đích:** Sử dụng để yêu cầu AI cập nhật tài liệu `srs.md` đã có sẵn, tích hợp thêm thông tin về phân hệ mới xây dựng nhằm đảm bảo tính đồng bộ của tài liệu dự án.

```markdown
# YÊU CẦU CẬP NHẬT TÀI LIỆU SRS (SRS DOCUMENT UPDATE REQUIREMENT)

Hãy cập nhật tệp tin `srs.md` hiện tại để tích hợp phân hệ Sổ tiết kiệm (Term Deposit) mới được thiết kế vào hệ thống, đảm bảo tuân thủ cấu trúc của tiêu chuẩn ISO/IEC/IEEE 29148:

1. **Tổng quan sản phẩm (Product Overview):** Thêm chức năng Mở sổ và Tất toán sổ vào mục 3.2.
2. **Kiến trúc Hệ thống (System Architecture Overview):** Cập nhật mô hình phân tầng và Biểu đồ tương tác Mermaid Diagram để thể hiện thêm các cấu phần `TermDepositController`, `TermDepositService`, và `TermDepositRepository`.
3. **Yêu cầu chức năng (Functional Requirements):** Thêm yêu cầu ID: `FR-004` (Mở sổ tiết kiệm) và `FR-005` (Tất toán sổ tiết kiệm) với đầy đủ luồng chính, luồng ngoại lệ và quy tắc nghiệp vụ.
4. **Quyền hạn người dùng (Permissions):** Thêm quyền truy cập vào ma trận phân quyền cho các endpoint `/api/v1/term-deposits/**`.
5. **Đặc tả API (API Specification):** Thêm mục 7.4 (API Mở sổ) và 7.5 (API Tất toán sổ) với cấu hình JSON Request/Response mẫu.
6. **Cơ sở dữ liệu (Database Spec):** Thêm đặc tả bảng `term_deposits` và cập nhật sơ đồ quan hệ thực thể (Mermaid ERD) thể hiện liên kết giữa `bank_accounts` và `term_deposits`.
7. **Quy tắc nghiệp vụ (Business Rules):** Thêm các quy tắc `BR-008` đến `BR-013` kiểm soát cách tính lãi suất kỳ hạn, rút trước hạn, rút quá hạn, cơ sở tính lịch 365 ngày và chặn tất toán lần 2.
8. **Ma trận truy vết (Traceability Matrix):** Ánh xạ các cấu phần code, API và bảng dữ liệu mới vào các yêu cầu `FR-004` và `FR-005`.
```

---

## 4. Prompt Tổng hợp Nhật ký Prompt (Prompts Compilation Prompt)

**Mục đích:** Sử dụng để yêu cầu AI tạo ra chính tệp tin `prompt.md` này để lưu trữ nhật ký làm việc cho các phiên làm việc tiếp theo.

```markdown
# YÊU CẦU TỔNG HỢP NHẬT KÝ PROMPT (PROMPTS COMPILATION REQUIREMENT)

Hãy tạo tệp tin `prompt.md` trong thư mục gốc của dự án bằng tiếng Việt. 
Ghi lại toàn bộ các prompt (lệnh yêu cầu) quan trọng đã trao đổi giữa tôi và bạn trong phiên làm việc này, cấu trúc hóa rõ ràng mục đích của từng prompt bao gồm:
1. Prompt khởi tạo tài liệu Đặc tả Yêu cầu Phần mềm (SRS) ban đầu từ mã nguồn.
2. Prompt thiết kế nghiệp vụ và lập trình mã nguồn phân hệ sổ tiết kiệm (Term Deposit) dựa trên hình ảnh yêu cầu.
3. Prompt cập nhật tài liệu SRS sau khi hoàn thành phần viết code.
4. Prompt tổng hợp này để lưu trữ nhật ký.
```

---

## 5. Prompt Lập Kế hoạch Triển khai (Implementation Planning Prompt)

**Mục đích:** Sử dụng để yêu cầu AI tạo bản kế hoạch chi tiết trước khi viết code, trình bày cho người dùng phê duyệt trước khi thực thi.

```markdown
Trước khi viết bất kỳ đoạn code nào, hãy tạo ra tệp tin implementation_plan.md với nội dung:

1. Tổng quan yêu cầu: Mô tả ngắn gọn bài toán cần giải quyết và mục tiêu đạt được.

2. Các câu hỏi mở (Open Questions): Liệt kê bất kỳ điểm mơ hồ nào trong yêu cầu
   cần người dùng làm rõ trước khi bắt đầu.

3. Các thay đổi đề xuất (Proposed Changes): Liệt kê đầy đủ các tệp tin cần tạo mới [NEW],
   chỉnh sửa [MODIFY] hoặc xóa [DELETE] theo từng thành phần:
   Enum, Entity, Repository, DTO, Service, Controller, Test.

4. Kế hoạch Xác minh (Verification Plan): Mô tả các lệnh kiểm thử sẽ chạy sau khi code xong
   và các kịch bản thủ công cần kiểm tra.

Sau khi tạo xong bản kế hoạch, dừng lại và chờ người dùng phê duyệt trước khi bắt đầu viết code.
```

---

## 6. Prompt Viết và Chạy Kiểm thử Tự động (Testing Prompt)

**Mục đích:** Sử dụng để yêu cầu AI viết Unit Test toàn diện cho service đã xây dựng và xác minh tính đúng đắn của thuật toán tính lãi.

```markdown
Sau khi hoàn thành phần code, hãy viết bộ Unit Test JUnit 5 + Mockito cho TermDepositService
trong thư mục src/test/java/com/banking/ bao phủ các kịch bản sau:

| Tên test | Kịch bản | Kết quả kỳ vọng |
|----------|----------|-----------------|
| testOpenTermDeposit_Success | Mở sổ thành công đủ số dư | Sổ ACTIVE, số dư tài khoản bị trừ đúng |
| testOpenTermDeposit_InsufficientBalance | Mở sổ khi tài khoản không đủ tiền | Ném BusinessException(400) |
| testSettleTermDeposit_EarlyWithdrawal | Tất toán trước hạn 1 ngày | Lãi tính theo 0.1%/năm toàn bộ số ngày |
| testSettleTermDeposit_OnTimeAndLateWithdrawal | Tất toán sau hạn 4 ngày | Lãi kỳ hạn + lãi 0.1%/năm cho 4 ngày quá hạn |
| testSettleTermDeposit_AlreadySettled | Tất toán sổ đã tất toán | Ném BusinessException(400) "Sổ tiết kiệm đã được tất toán trước đó" |

Yêu cầu kỹ thuật:
- Dùng @ExtendWith(MockitoExtension.class) để cô lập dependency.
- Mock TermDepositRepository và BankAccountRepository.
- Dùng BigDecimal cho phép so sánh tài chính chính xác.
- Dùng assertThrows() cho kịch bản ném ngoại lệ.
- Dùng verify() để kiểm tra số lần gọi repository.

Sau đó chạy: ./gradlew test và xem kết quả tại build/reports/tests/test/index.html
```

---

## 7. Prompt Kiểm tra Bảo mật và Nợ kỹ thuật (Security & Technical Debt Audit Prompt)

**Mục đích:** Sử dụng để yêu cầu AI thực hiện đánh giá bảo mật OWASP và phát hiện nợ kỹ thuật trong mã nguồn, sau đó ghi vào phần 18-19 của tài liệu SRS.

```markdown
Hãy phân tích toàn bộ mã nguồn hiện tại theo chiều sâu và liệt kê rủi ro bảo mật
theo framework OWASP Top 10 API Security:

1. A01 - Broken Object Level Authorization:
   Có endpoint nào trả về dữ liệu của tất cả người dùng mà không lọc theo quyền sở hữu không?

2. A03 - Sensitive Data Exposure:
   Có trường dữ liệu nhạy cảm (mật khẩu, hash) bị phơi bày qua JSON response không?

3. A07 - Security Misconfiguration:
   Có thông tin nhạy cảm (mật khẩu DB) bị hardcode trong tệp cấu hình không?

4. A08 - Software & Data Integrity Failures:
   Khóa ký JWT có được tạo ngẫu nhiên mỗi lần khởi động không?
   Điều này ảnh hưởng gì đến tính khả dụng và khả năng mở rộng?

Nợ kỹ thuật cần tìm kiếm:
- Controller nào gọi trực tiếp Repository thay vì qua Service?
- Lỗi logic nào trong GlobalExceptionHandler khi gom lỗi Validation?
- Cấu hình thừa không khớp với DB thực tế trong SecurityConfig?

Ghi tất cả phát hiện và đề xuất ưu tiên Cao/Trung bình/Thấp vào phần 18 và 19 của srs.md.
```

---

## 8. Prompt Thiết kế Thực thể JPA Chuẩn Tài chính (JPA Entity Design Prompt)

**Mục đích:** Sử dụng khi cần AI thiết kế Entity JPA mới với đầy đủ các quy tắc kỹ thuật dành cho hệ thống tài chính.

```markdown
Hãy thiết kế lớp Entity JPA mới tuân thủ các quy tắc kỹ thuật tài chính sau:

1. Độ chính xác tài chính:
   - Tất cả cột lưu trữ số tiền: DECIMAL(19,4) trong DB và BigDecimal trong Java.
   - Tuyệt đối không dùng double hoặc float cho giá trị tiền tệ.

2. Kiểu dữ liệu ngày tháng:
   - LocalDate cho ngày thuần túy (không có giờ/phút/giây).
   - LocalDateTime cho thời điểm tạo/cập nhật bản ghi.

3. Enum trạng thái:
   - Lưu dạng VARCHAR(20) với @Enumerated(EnumType.STRING) để dễ đọc trong DB.

4. Quan hệ Many-to-One:
   - Khai báo fetch = FetchType.LAZY để tránh N+1 query.
   - Không dùng CascadeType.REMOVE để bảo toàn lịch sử giao dịch.

5. Timestamp tự động:
   - Dùng @PrePersist để tự động gán giá trị createdAt khi tạo bản ghi mới.
   - Đánh dấu updatable = false trên cột createdAt.

6. Lombok:
   - Sử dụng @Getter, @Setter, @NoArgsConstructor, @AllArgsConstructor, @Builder.

7. Ghi chú:
   - Thêm comment tiếng Việt trên mỗi trường quan trọng để giải thích ý nghĩa nghiệp vụ.
```

---

## 9. Prompt Thiết kế API RESTful Nhất quán (RESTful API Consistency Prompt)

**Mục đích:** Sử dụng khi yêu cầu AI thiết kế và triển khai API endpoint mới đảm bảo nhất quán với kiến trúc hiện tại của dự án.

```markdown
Hãy thiết kế và triển khai API endpoint mới đảm bảo nhất quán với kiến trúc Spring Boot
hiện tại của dự án Core Banking:

1. Cấu trúc URL:
   - Base path: /api/v1/ (giữ nhất quán với các API hiện có)
   - Tên resource dạng số nhiều, kebab-case: ví dụ /term-deposits
   - Dùng HTTP Method đúng ngữ nghĩa:
     POST /term-deposits/open (tạo mới)
     POST /term-deposits/{id}/settle (thực hiện hành động nghiệp vụ)

2. Định dạng phản hồi:
   Tất cả phải bọc trong ApiResponse<T>:
   { "code": 200, "message": "...", "data": { ... } }

3. Request Body:
   - Dùng DTO riêng cho Request và Response, không dùng trực tiếp Entity.
   - Thêm @Valid trên @RequestBody để kích hoạt Bean Validation.
   - Trường tùy chọn phải có giá trị mặc định hợp lý.

4. Bảo mật:
   - Để Spring Security tự bảo vệ endpoint qua SecurityConfig.
   - Không thêm annotation bảo mật tại Controller.

5. Xử lý lỗi:
   - Ném BusinessException(httpStatusCode, message) cho lỗi nghiệp vụ.
   - Không dùng try/catch trong Controller – để GlobalExceptionHandler xử lý tập trung.

6. Giao dịch DB:
   - Đánh dấu @Transactional trên các phương thức Service thực hiện nhiều thao tác DB
     để đảm bảo tính toàn vẹn ACID (thành công toàn bộ hoặc rollback toàn bộ).
```
