# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SOFTWARE REQUIREMENTS SPECIFICATION - SRS)

## HỆ THỐNG CORE BANKING

---

# 1. Thông tin Tài liệu (Document Information)

### 1.1. Thông tin chung

* **Tên dự án:** Core Banking System (Hệ thống Ngân hàng lõi)
* **Phiên bản:** 1.1.0
* **Ngày phát hành:** 07/07/2026
* **Tác giả:** Trợ lý AI (Antigravity)
* **Tiêu chuẩn áp dụng:** ISO/IEC/IEEE 29148:2018 (Systems and software engineering — Life cycle processes —
  Requirements engineering)

### 1.2. Lịch sử Thay đổi (Revision History)

| Phiên bản | Ngày       | Mô tả thay đổi                                                           | Tác giả      | Trạng thái |
|:----------|:-----------|:-------------------------------------------------------------------------|:-------------|:-----------|
| 1.0.0     | 07/07/2026 | Khởi tạo tài liệu SRS bằng cách đảo ngược mã nguồn (Reverse Engineering) | AI Generated | Hoàn thành |
| 1.1.0     | 07/07/2026 | Thiết kế và tích hợp phân hệ Mở và Tất toán sổ tiết kiệm (Term Deposit)  | AI Generated | Hoàn thành |

---

# 2. Giới thiệu (Introduction)

### 2.1. Mục đích (Purpose)

Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này mô tả toàn bộ các yêu cầu chức năng, phi chức năng, kiến trúc hệ thống, cấu
trúc dữ liệu và các quy tắc nghiệp vụ của ứng dụng **Core Banking**. Tài liệu này được xây dựng dựa trên việc phân tích
đảo ngược mã nguồn thực tế của hệ thống nhằm cung cấp cái nhìn chi tiết và khách quan nhất về trạng thái hiện tại của
phần mềm phục vụ cho các bên liên quan bao gồm: Lập trình viên, Kiểm thử viên, Kiến trúc sư phần mềm, Quản lý dự án và
các Đội ngũ bảo trì trong tương lai.

### 2.2. Phạm vi (Scope)

Hệ thống **Core Banking** được phát triển nhằm mục đích quản lý thông tin khách hàng, các tài khoản thanh toán và các
tài khoản gửi tiết kiệm có kỳ hạn. Các phân hệ chính bao gồm:

* **Xác thực và phân quyền (Authentication & Authorization):** Cho phép khách hàng đăng ký mới và đăng nhập thông qua cơ
  chế mã thông báo bảo mật JWT (JSON Web Token).
* **Quản lý tài khoản ngân hàng (Bank Account Management):** Cung cấp các chức năng truy vấn thông tin tài khoản ngân
  hàng, số dư và loại tài khoản của khách hàng.
* **Quản lý sổ tiết kiệm (Term Deposit Management) [Mới]:** Hỗ trợ mở sổ tiết kiệm trực tuyến trích tiền từ tài khoản
  thanh toán, tất toán sổ tiết kiệm đúng hạn/quá hạn/trước hạn với công thức tính lãi chuẩn xác và cập nhật tự động số
  dư tài khoản thanh toán.

### 2.3. Đối tượng Hướng đến (Intended Audience)

* **Business Analysts & Product Owners:** Sử dụng làm tài liệu tham chiếu nghiệp vụ gốc để cải tiến tính năng.
* **Software Architects & Developers:** Hiểu được cấu trúc hiện tại, các lỗ hổng bảo mật và nợ kỹ thuật để lên kế hoạch
  tái cấu trúc.
* **QA / QC Engineers:** Dùng để xây dựng các kịch bản kiểm thử (Test Cases) và kế hoạch kiểm thử tự động.
* **Project Managers:** Đánh giá độ phủ dự án và lập kế hoạch bàn giao, phát triển pha tiếp theo.

### 2.4. Định nghĩa và Từ viết tắt (Definitions and Acronyms)

| Thuật ngữ / Từ viết tắt | Định nghĩa                                                                    |
|:------------------------|:------------------------------------------------------------------------------|
| **API**                 | Application Programming Interface - Giao diện lập trình ứng dụng              |
| **JWT**                 | JSON Web Token - Một phương thức xác thực phi trạng thái sử dụng chuỗi mã hóa |
| **DTO**                 | Data Transfer Object - Đối tượng truyền dữ liệu giữa các tầng                 |
| **JPA / Hibernate**     | Công nghệ ánh xạ cơ sở dữ liệu quan hệ sang lập trình hướng đối tượng (ORM)   |
| **BCrypt**              | Thuật toán băm mật khẩu bảo mật một chiều                                     |
| **CMND / CCCD**         | Chứng minh nhân dân / Căn cước công dân                                       |
| **VND**                 | Việt Nam Đồng - Đơn vị tiền tệ mặc định của tài khoản                         |

### 2.5. Tài liệu Tham khảo (References)

* Mã nguồn hệ thống Core Banking (Java Spring Boot).
* Tiêu chuẩn ISO/IEC/IEEE 29148:2018.
* Tài liệu Spring Security và JSON Web Token (JJWT).

---

# 3. Tổng quan Sản phẩm (Product Overview)

### 3.1. Bối cảnh Sản phẩm (Product Perspective)

Hệ thống Core Banking hiện tại hoạt động dưới dạng một ứng dụng dịch vụ backend độc lập được xây dựng trên nền tảng *
*Spring Boot (v3.2.4)** và cơ sở dữ liệu **MySQL**. Hệ thống sử dụng mô hình RESTful API để giao tiếp với các ứng dụng
khách hàng (Mobile App hoặc Web App).

### 3.2. Các Tính năng Chính của Sản phẩm (Product Functions)

* **Đăng ký Khách hàng (Register):** Cho phép người dùng đăng ký thông tin cá nhân bao gồm họ tên, email, mật khẩu, số
  điện thoại, số CMND/CCCD, ngày sinh và địa chỉ.
* **Đăng nhập Hệ thống (Login):** Xác thực người dùng bằng email và mật khẩu, cấp mã thông báo JWT.
* **Truy vấn Danh sách Tài khoản Ngân hàng (Get Bank Accounts):** Liệt kê toàn bộ các tài khoản ngân hàng hiện có trên
  hệ thống kèm thông tin chi tiết của khách hàng sở hữu.
* **Mở sổ tiết kiệm (Open Term Deposit) [Mới]:** Trích tiền từ tài khoản thanh toán của khách hàng để gửi tiết kiệm với
  các kỳ hạn 1 tháng, 6 tháng, 12 tháng kèm mức lãi suất tương ứng.
* **Tất toán sổ tiết kiệm (Term Deposit Settlement) [Mới]:** Cho phép khách hàng tất toán sổ rút gốc và lãi bất kỳ lúc
  nào, hệ thống tự động phân loại hình thức rút (đúng hạn/quá hạn/trước hạn) để tính lãi chính xác và cộng hoàn trả vào
  tài khoản thanh toán.

### 3.3. Các Nhóm Người dùng (User Classes)

* **Khách hàng (Customer):** Người dùng thông thường sử dụng hệ thống để thực hiện giao dịch, mở sổ tiết kiệm, tất toán
  sổ và quản lý tài khoản cá nhân.
* **Quản trị viên (Admin):** Người dùng có quyền lực cao nhất dùng để quản trị hệ thống.
* **Khách viếng thăm (Guest / Anonymous):** Người chưa được định danh, chỉ được phép gọi các API đăng ký và đăng nhập.

### 3.4. Môi trường Hoạt động (Operating Environment)

* **Hệ điều hành:** Độc lập nền tảng (chạy trên Java Virtual Machine - JVM).
* **Môi trường thực thi:** Java Development Kit (JDK) 17 trở lên.
* **Cơ sở dữ liệu:** MySQL Server (phiên bản 8.0 trở lên).
* **Framework:** Spring Boot 3.2.4, Spring Security, Spring Data JPA.

### 3.5. Ràng buộc (Constraints)

* **Độ chính xác tài chính:** Hệ thống bắt buộc sử dụng kiểu dữ liệu `BigDecimal` cho số dư tài khoản (`balance`) và các
  giá trị số dư, gốc, lãi của sổ tiết kiệm với độ chính xác cao (scale = 4) để tránh sai số dấu phẩy động của các phép
  toán trên máy tính.
* **Phụ thuộc Thư viện:** Hệ thống phụ thuộc vào thư viện bảo mật ngoài `io.jsonwebtoken (jjwt)` phiên bản `0.11.5` để
  sinh và phân tích mã thông báo bảo mật.
* **Sinh khóa JWT ngẫu nhiên:** Khóa bí mật ký số JWT được tạo ngẫu nhiên tại thời điểm chạy ứng dụng, do đó không duy
  trì trạng thái phiên làm việc khi khởi động lại máy chủ.

### 3.6. Giả định và Ước lượng (Assumptions)

* **Giả định:** Khách hàng đăng ký tài khoản thành công sẽ tự động ở trạng thái kích hoạt hoạt động (
  `CustomerStatus.ACTIVE`) và mang vai trò mặc định là `CUSTOMER`.
* **Giả định:** Tất cả các tài khoản ngân hàng mặc định sử dụng đơn vị tiền tệ là `VND` trừ khi có cấu hình cụ thể khác.

### 3.7. Sự phụ thuộc (Dependencies)

* Ứng dụng phụ thuộc hoàn toàn vào dịch vụ MySQL đang chạy trên cổng `3306` tại địa chỉ localhost. Nếu cơ sở dữ liệu
  ngừng hoạt động hoặc sai thông tin xác thực (`root`/`12345678`), ứng dụng sẽ không thể khởi động thành công.

---

# 4. Kiến trúc Hệ thống (System Architecture Overview)

### 4.1. Kiến trúc phân tầng (Layered Architecture)

Hệ thống tuân thủ kiến trúc phân tầng truyền thống trong Spring Boot bao gồm 3 tầng chính cùng với tầng bảo mật đứng
trước:

```
[Client Request] 
      │
      ▼
┌────────────────────────────────────────────────────────────────────────┐
│ 1. Security Layer (JwtAuthenticationFilter -> SecurityConfig)          │
└────────────────────────────────────────────────────────────────────────┘
      │
      ▼
┌────────────────────────────────────────────────────────────────────────┐
│ 2. Controller Layer (Presentation - REST Controllers & Advice)          │
└────────────────────────────────────────────────────────────────────────┘
      │
      ▼
┌────────────────────────────────────────────────────────────────────────┐
│ 3. Service Layer (Business Logic - AuthService, TermDepositService)    │
└────────────────────────────────────────────────────────────────────────┘
      │
      ▼
┌────────────────────────────────────────────────────────────────────────┐
│ 4. Repository & DB Layer (Data Access - JPA Repositories & Entities)    │
└────────────────────────────────────────────────────────────────────────┘
```

* **Security Layer:** Đánh chặn mọi yêu cầu đến hệ thống để phân tích token JWT trong header `Authorization`. Nếu hợp
  lệ, đưa thông tin người dùng vào ngữ cảnh bảo mật (`SecurityContextHolder`).
* **Controller Layer:** Tiếp nhận các yêu cầu HTTP, kiểm tra hợp lệ dữ liệu đầu vào thông qua các annotation
  validation (`@Valid`), và điều hướng đến tầng dịch vụ. Quản lý phản hồi đồng bộ thông qua `ApiResponse` và xử lý ngoại
  lệ tập trung thông qua `@RestControllerAdvice`.
* **Service Layer:** Triển khai các luồng nghiệp vụ lớn (Đăng ký khách hàng, đăng nhập, mở sổ tiết kiệm, tính toán lãi
  suất tất toán).
* **Repository & Data Access Layer:** Sử dụng Spring Data JPA để ánh xạ và tương tác với cơ sở dữ liệu MySQL dưới dạng
  thực thể ORM.

### 4.2. Biểu đồ tương tác các cấu phần chính (Mermaid Diagram)

```mermaid
graph TD
    Client[Client / Người dùng]
    
    subgraph Spring_Boot_Application [Ứng dụng Spring Boot]
        subgraph Security_Module [Mô-đun Bảo mật]
            JwtFilter[JwtAuthenticationFilter]
            JwtUtil[JwtUtil]
            SecConfig[SecurityConfig]
            UserDetailsService[CustomUserDetailsService]
        end
        
        subgraph Controller_Module [Mô-đun Điều khiển]
            AuthController[AuthController]
            BankController[BankAccountController]
            TermController[TermDepositController]
            GlobalHandler[GlobalExceptionHandler]
        end
        
        subgraph Service_Module [Mô-đun Nghiệp vụ]
            AuthService[AuthService]
            TermService[TermDepositService]
        end
        
        subgraph Repository_Module [Mô-đun Dữ liệu]
            CustRepo[CustomerRepository]
            BankRepo[BankAccountRepository]
            TermRepo[TermDepositRepository]
        end
    end
    
    Database[(MySQL Database)]
    
    Client -->|1. Yêu cầu HTTP| JwtFilter
    JwtFilter -->|2. Phân tích & Xác thực Token| JwtUtil
    JwtFilter -->|3. Tải thông tin User| UserDetailsService
    UserDetailsService -->|Truy vấn Email| CustRepo
    JwtFilter -->|4. Kiểm tra Phân quyền| SecConfig
    
    SecConfig -->|Cho phép qua| AuthController
    SecConfig -->|Cho phép qua| BankController
    SecConfig -->|Cho phép qua| TermController
    
    AuthController -->|Gọi Nghiệp vụ| AuthService
    BankController -->|Gọi trực tiếp Repo| BankRepo
    TermController -->|Gọi Nghiệp vụ| TermService
    
    AuthService -->|Đọc / Ghi| CustRepo
    TermService -->|Đọc / Ghi| TermRepo
    TermService -->|Cập nhật số dư| BankRepo
    
    CustRepo -->|Đọc / Ghi| Database
    BankRepo -->|Đọc / Ghi| Database
    TermRepo -->|Đọc / Ghi| Database
    
    GlobalHandler -.->|Bắt lỗi và phản hồi| Client
```

---

# 5. Yêu cầu Chức năng (Functional Requirements)

### 5.1. Phân hệ Xác thực & Phân quyền (Authentication & Authorization)

#### Yêu cầu ID: FR-001

* **Tên tính năng:** Đăng ký tài khoản khách hàng mới (Customer Registration)
* **Mô tả:** Cho phép người dùng mới tạo một hồ sơ khách hàng trên hệ thống để bắt đầu sử dụng dịch vụ.
* **Tác nhân:** Khách viếng thăm (Guest)
* **Điều kiện tiên quyết:** Chưa có phiên đăng nhập, email đăng ký chưa tồn tại trên hệ thống.
* **Tác nhân kích hoạt:** Người dùng gửi yêu cầu POST tới `/api/v1/auth/register` với các thông tin cá nhân.
* **Luồng xử lý chính:**
    1. Hệ thống tiếp nhận yêu cầu đăng ký với dữ liệu đầu vào.
    2. Hệ thống thực hiện kiểm tra tính hợp lệ của dữ liệu (Validate định dạng email, mật khẩu, độ dài số điện thoại,
       định dạng số CMND/CCCD, ngày sinh hợp lệ).
    3. Hệ thống tìm kiếm trong cơ sở dữ liệu xem email đã đăng ký trước đó hay chưa.
    4. Nếu email chưa tồn tại, hệ thống băm mật khẩu thô bằng mã hóa BCrypt.
    5. Hệ thống khởi tạo đối tượng Customer mới với vai trò mặc định là `CUSTOMER` và trạng thái hoạt động mặc định là
       `ACTIVE`.
    6. Lưu trữ thông tin khách hàng vào cơ sở dữ liệu.
    7. Trả về mã trạng thái HTTP 201 Created kèm thông báo đăng ký thành công.
* **Luồng thay thế (Alternative Flow):** Không có.
* **Luồng ngoại lệ (Exception Flow):**
    * **EX-001 (Dữ liệu không hợp lệ):** Nếu bất kỳ trường dữ liệu nào vi phạm quy tắc validation (ví dụ: ngày sinh ở
      tương lai, mật khẩu ngắn hơn 6 ký tự), hệ thống trả về mã trạng thái HTTP 400 Bad Request kèm theo danh sách các
      trường lỗi.
    * **EX-002 (Trùng lặp email):** Nếu email đã tồn tại trên hệ thống, ném ra lỗi `BusinessException` với mã lỗi `400`
      và thông điệp `"Email already in use"`.
* **Điều kiện sau:** Một bản ghi khách hàng mới được lưu vào bảng `customers` với mật khẩu đã mã hóa.
* **Quy tắc nghiệp vụ:**
    * Email, Số điện thoại và Số CMND/CCCD phải là duy nhất trên toàn hệ thống.
    * Mật khẩu lưu trữ bắt buộc phải được băm một chiều.
* **Tiêu chí nghiệm thu (Acceptance Criteria):**
    * Tạo được khách hàng mới thành công khi truyền đủ và đúng dữ liệu.
    * Không cho phép tạo tài khoản trùng email đã có trong DB.
    * Mật khẩu hiển thị trong DB phải là chuỗi băm BCrypt, không được lộ thông tin mật khẩu thô.

#### Yêu cầu ID: FR-002

* **Tên tính năng:** Đăng nhập hệ thống (Customer Login)
* **Mô tả:** Xác thực thông tin đăng nhập của khách hàng và cung cấp mã thông báo JWT để sử dụng các API yêu cầu xác
  thực.
* **Tác nhân:** Khách viếng thăm (Guest), Khách hàng (Customer)
* **Điều kiện tiên quyết:** Khách hàng đã được đăng ký tài khoản thành công trên hệ thống.
* **Tác nhân kích hoạt:** Gửi yêu cầu POST tới `/api/v1/auth/login` kèm theo email và mật khẩu hợp lệ.
* **Luồng xử lý chính:**
    1. Hệ thống tiếp nhận yêu cầu đăng nhập chứa email và mật khẩu.
    2. Thực hiện kiểm tra tính hợp lệ định dạng dữ liệu (validation).
    3. Sử dụng `AuthenticationManager` của Spring Security để kiểm tra độ chính xác của thông tin xác thực.
    4. Sau khi xác thực thành công, hệ thống tải thông tin người dùng lên ngữ cảnh bảo mật và sinh mã thông báo JWT có
       chứa các thông tin định danh và quyền hạn của người dùng.
    5. Trả về mã thông báo JWT cho khách hàng với thời hạn hiệu lực là 10 giờ.
* **Luồng thay thế:** Không có.
* **Luồng ngoại lệ:**
    * **EX-001 (Sai thông tin đăng nhập):** Nếu email hoặc mật khẩu không khớp, ném ra lỗi `BusinessException` với mã
      lỗi `401` và thông điệp `"Incorrect username or password"`.
    * **EX-002 (Lỗi định dạng đầu vào):** Hệ thống trả về lỗi HTTP 400 Bad Request nếu định dạng email không hợp lệ hoặc
      mật khẩu trống.
* **Điều kiện sau:** Trả về token JWT cho người dùng. Các yêu cầu tiếp theo phải đính kèm token này trong Header
  `Authorization`.
* **Quy tắc nghiệp vụ:**
    * Mã thông báo JWT được ký bằng thuật toán HS256 với khóa ký sinh ngẫu nhiên tại runtime.
    * Thời gian hết hạn của token được ấn định cứng là 10 tiếng kể từ thời điểm phát hành.
* **Tiêu chí nghiệm thu:**
    * Đăng nhập thành công trả về chuỗi Token JWT hợp lệ.
    * Đăng nhập thất bại trả về lỗi 401 và không có Token nào được sinh ra.

---

### 5.2. Phân hệ Quản lý Tài khoản Ngân hàng (Bank Account Management)

#### Yêu cầu ID: FR-003

* **Tên tính năng:** Truy vấn Danh sách Tài khoản Ngân hàng (Fetch All Bank Accounts)
* **Mô tả:** Lấy danh sách toàn bộ các tài khoản ngân hàng hiện có trên hệ thống cơ sở dữ liệu.
* **Tác nhân:** Khách hàng (Customer)
* **Điều kiện tiên quyết:** Người dùng đã đăng nhập và gửi kèm token JWT hợp lệ trong Header của yêu cầu HTTP.
* **Tác nhân kích hoạt:** Yêu cầu GET gửi tới đường dẫn `/api/v1/bankAccounts`.
* **Luồng xử lý chính:**
    1. Hệ thống bắt giữ yêu cầu HTTP thông qua bộ lọc `JwtAuthenticationFilter`, kiểm tra tính hợp lệ của Token JWT.
    2. Nếu Token hợp lệ, chuyển yêu cầu tới `BankAccountController`.
    3. Controller gọi trực tiếp phương thức `bankAccountRepository.findAll()` để quét toàn bộ dữ liệu trong bảng
       `bank_accounts`.
    4. Trả về mã trạng thái HTTP 200 OK cùng danh sách tất cả các tài khoản ngân hàng tìm thấy kèm chi tiết thực thể
       khách hàng sở hữu.
* **Luồng thay thế:** Không có.
* **Luồng ngoại lệ:**
    * **EX-001 (Token không hợp lệ hoặc hết hạn):** Bộ lọc bảo mật ngăn chặn yêu cầu và chuyển hướng qua
      `CustomAuthenticationEntryPoint` trả về mã trạng thái HTTP 401 Unauthorized.
    * **EX-002 (Không có token trong header):** Bộ lọc bảo mật trả về mã trạng thái HTTP 401 Unauthorized.
* **Điều kiện sau:** Thông tin danh sách toàn bộ tài khoản ngân hàng trong cơ sở dữ liệu được hiển thị trên Client.
* **Quy tắc nghiệp vụ:** API này quét toàn bộ dữ liệu tài khoản và thông tin khách hàng nhạy cảm.
* **Tiêu chí nghiệm thu:**
    * Trả về danh sách tài khoản ngân hàng định dạng JSON chuẩn.
    * Ngăn chặn người dùng chưa xác thực truy cập.

---

### 5.3. Phân hệ Quản lý Sổ Tiết kiệm (Term Deposit Management) [Mới]

#### Yêu cầu ID: FR-004

* **Tên tính năng:** Mở Sổ Tiết kiệm mới (Open Term Deposit)
* **Mô tả:** Cho phép khách hàng trích tiền từ tài khoản thanh toán để mở một sổ tiết kiệm có kỳ hạn trên hệ thống.
* **Tác nhân:** Khách hàng (Customer)
* **Điều kiện tiên quyết:** Khách hàng đã đăng nhập thành công, sở hữu tài khoản thanh toán ở trạng thái `ACTIVE` và số
  dư khả dụng lớn hơn hoặc bằng số tiền gốc muốn gửi.
* **Tác nhân kích hoạt:** Gửi yêu cầu POST tới `/api/v1/term-deposits/open` kèm theo mã tài khoản nguồn, số tiền gốc và
  kỳ hạn gửi.
* **Luồng xử lý chính:**
    1. Bộ lọc bảo mật xác nhận danh tính người dùng qua Token JWT.
    2. Tiếp nhận yêu cầu chứa `bankAccountId`, `principal`, `termMonths`, `interestRate` (tùy chọn) và `depositDate` (
       tùy chọn).
    3. Kiểm tra tính hợp lệ dữ liệu (số tiền gửi tối thiểu 100,000 VND).
    4. Kiểm tra sự tồn tại và trạng thái hoạt động của tài khoản thanh toán nguồn.
    5. Kiểm tra số dư tài khoản thanh toán có đủ trích nợ hay không.
    6. Trừ số dư tài khoản thanh toán bằng đúng số tiền gốc gửi.
    7. Xác định lãi suất gửi: Nếu Client không gửi lãi suất lên, hệ thống tự động gán theo kỳ hạn (1 tháng -> 3.0%, 6
       tháng -> 4.5%, 12 tháng -> 5.5%).
    8. Xác định ngày gửi (mặc định hôm nay) và tính ngày đáo hạn (`depositDate.plusMonths(termMonths)`).
    9. Tạo thực thể `TermDeposit` mới ở trạng thái `ACTIVE` và lưu vào DB.
    10. Trả về mã trạng thái HTTP 200 OK kèm thông tin chi tiết sổ tiết kiệm vừa mở.
* **Luồng thay thế:** Không có.
* **Luồng ngoại lệ:**
    * **EX-001 (Tài khoản thanh toán không tồn tại hoặc bị khóa):** Trả về lỗi `404 Not Found` hoặc `400 Bad Request`.
    * **EX-002 (Không đủ số dư khả dụng):** Ném lỗi `BusinessException` (400, "Insufficient balance in bank account").
* **Điều kiện sau:** Một bản ghi sổ tiết kiệm được tạo mới trong bảng `term_deposits` và số dư tài khoản thanh toán bị
  khấu trừ.

#### Yêu cầu ID: FR-005

* **Tên tính năng:** Tất toán Sổ Tiết kiệm (Term Deposit Settlement)
* **Mô tả:** Tất toán sổ tiết kiệm đang hoạt động, thực hiện tính toán tiền gốc và lãi thực tế, cộng hoàn trả lại số
  tiền vào tài khoản thanh toán gốc.
* **Tác nhân:** Khách hàng (Customer)
* **Điều kiện tiên quyết:** Khách hàng đã đăng nhập thành công, sở hữu sổ tiết kiệm ở trạng thái hoạt động `ACTIVE`.
* **Tác nhân kích hoạt:** Gửi yêu cầu POST tới `/api/v1/term-deposits/{id}/settle` kèm theo `settlementDate` (tùy chọn,
  mặc định là ngày hôm nay).
* **Luồng xử lý chính:**
    1. Kiểm tra xác thực Token JWT.
    2. Tìm kiếm sổ tiết kiệm theo `id`.
    3. Kiểm tra xem trạng thái sổ tiết kiệm có phải là `ACTIVE` hay không.
    4. Đọc tài khoản thanh toán liên kết và kiểm tra xem tài khoản có hoạt động (`ACTIVE`) không.
    5. Xác định ngày tất toán thực tế (mặc định hôm nay) và số ngày thực tế gửi.
    6. **Phân nhánh tính toán tiền lãi:**
        * **Trường hợp Tất toán Sớm (Rút trước hạn):** Nếu ngày tất toán trước ngày đáo hạn (
          `settlementDate < maturityDate`). Tính tiền lãi dựa trên toàn bộ số ngày gửi thực tế ở mức lãi suất không kỳ
          hạn (`0.1%/năm`).
        * **Trường hợp Tất toán Đúng hạn / Quá hạn:** Nếu `settlementDate >= maturityDate`.
            * Tính lãi trong hạn: Bằng số ngày từ ngày gửi đến ngày đáo hạn nhân với lãi suất kỳ hạn ban đầu.
            * Tính lãi quá hạn: Bằng số ngày quá hạn thực tế nhân với lãi suất không kỳ hạn (`0.1%/năm`).
            * Tổng lãi = Lãi trong hạn + Lãi quá hạn.
    7. Tính tổng tiền nhận về = Tiền gốc + Tiền lãi.
    8. Cộng tổng tiền này vào số dư của tài khoản thanh toán gốc.
    9. Cập nhật thực thể `TermDeposit`: Trạng thái thành `SETTLED`, lưu ngày tất toán thực tế, số tiền lãi kiếm được và
       tổng tiền trả về.
    10. Trả về mã trạng thái HTTP 200 OK kèm thông tin tất toán chi tiết.
* **Luồng thay thế:** Không có.
* **Luồng ngoại lệ:**
    * **EX-001 (Sổ tiết kiệm không tồn tại):** Trả về lỗi `404 Not Found`.
    * **EX-002 (Sổ tiết kiệm đã được tất toán từ trước):** Ném lỗi `BusinessException` (400, "Sổ tiết kiệm đã được tất
      toán trước đó").
    * **EX-003 (Ngày tất toán trước ngày gửi):** Ném lỗi `BusinessException` (400, "Settlement date cannot be before
      deposit date").
* **Điều kiện sau:** Trạng thái sổ tiết kiệm chuyển sang `SETTLED`, số dư tài khoản thanh toán nguồn được cộng thêm số
  tiền gốc và lãi.

---

# 6. Vai trò và Quyền hạn Người dùng (User Roles & Permissions)

Hệ thống có cấu trúc phân quyền dựa trên Vai trò (Role-Based Access Control - RBAC). Có 3 vai trò chính tồn tại trong hệ
thống:

### 6.1. Chi tiết các Vai trò

1. **Khách viếng thăm (Guest):**
    * Người dùng chưa thực hiện xác thực với hệ thống.
    * Chỉ có quyền gọi các API đăng ký tài khoản mới và đăng nhập.
2. **Khách hàng (Customer):**
    * Người dùng có tài khoản hoạt động và đã xác thực thành công.
    * Mang thẩm quyền `ROLE_CUSTOMER` trong hệ thống Spring Security.
    * Có quyền thực hiện các truy vấn bảo mật liên quan đến tài khoản ngân hàng, mở và tất toán sổ tiết kiệm.
3. **Quản trị viên (Admin):**
    * Quyền tối cao, có đầy đủ quyền tương tự Customer và quyền quản lý toàn hệ thống.

### 6.2. Ma trận Quyền hạn (Permission Matrix)

| Chức năng                   | Đường dẫn API                       | Phương thức | Khách viếng thăm (Guest) | Khách hàng (Customer) | Quản trị viên (Admin) |
|:----------------------------|:------------------------------------|:------------|:------------------------:|:---------------------:|:---------------------:|
| **Đăng ký tài khoản**       | `/api/v1/auth/register`             | POST        |         Cho phép         |       Cho phép        |       Cho phép        |
| **Đăng nhập**               | `/api/v1/auth/login`                | POST        |         Cho phép         |       Cho phép        |       Cho phép        |
| **Xem danh sách tài khoản** | `/api/v1/bankAccounts`              | GET         |     Bị từ chối (401)     |       Cho phép        |       Cho phép        |
| **Mở sổ tiết kiệm**         | `/api/v1/term-deposits/open`        | POST        |     Bị từ chối (401)     |       Cho phép        |       Cho phép        |
| **Tất toán sổ tiết kiệm**   | `/api/v1/term-deposits/{id}/settle` | POST        |     Bị từ chối (401)     |       Cho phép        |       Cho phép        |

---

# 7. Đặc tả API (API Specification)

Toàn bộ các phản hồi thành công và thất bại nghiệp vụ của hệ thống được bao bọc bởi cấu trúc JSON chuẩn
`ApiResponse<T>`:

```json
{
  "code": "Mã phản hồi số nguyên (ví dụ: 200)",
  "message": "Thông điệp mô tả kết quả xử lý",
  "data": "Dữ liệu trả về (có thể là đối tượng, danh sách hoặc null)"
}
```

### 7.1. API Đăng ký Tài khoản Khách hàng

* **URL:** `/api/v1/auth/register`
* **Method:** `POST`
* **Mục đích:** Đăng ký mới một hồ sơ khách hàng.
* **Yêu cầu xác thực:** Không (Permit All)
* **Định dạng dữ liệu yêu cầu (Request Body):**

```json
{
  "fullName": "Nguyen Van A",
  "email": "nguyenvana@gmail.com",
  "password": "securepassword123",
  "phoneNumber": "0912345678",
  "identityNumber": "123456789012",
  "dateOfBirth": "1995-10-15",
  "address": "123 Đường ABC, Quận 1, TP. Hồ Chí Minh"
}
```

* **Định dạng dữ liệu phản hồi thành công (Response - 201 Created):**

```json
{
  "code": 200,
  "message": "Register successfully",
  "data": null
}
```

### 7.2. API Đăng nhập Hệ thống

* **URL:** `/api/v1/auth/login`
* **Method:** `POST`
* **Mục đích:** Xác thực người dùng và nhận Token JWT.
* **Yêu cầu xác thực:** Không (Permit All)
* **Định dạng dữ liệu yêu cầu (Request Body):**

```json
{
  "email": "nguyenvana@gmail.com",
  "password": "securepassword123"
}
```

* **Định dạng dữ liệu phản hồi thành công (Response - 200 OK):**

```json
{
  "code": 200,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9DVVNUT01FUiJ9XSwic3ViIjoibmd1eWVudmFuYUBnbWFpbC5jb20iLCJpYXQiOjE3MDQxNDQwMDAsImV4cCI6MTcwNDE4MDAwMH0.signature"
  }
}
```

### 7.3. API Truy vấn Danh sách Tài khoản Ngân hàng

* **URL:** `/api/v1/bankAccounts`
* **Method:** `GET`
* **Mục đích:** Lấy toàn bộ danh sách tài khoản ngân hàng đang quản lý trên hệ thống.
* **Yêu cầu xác thực:** Có (Yêu cầu Token Bearer)
* **Định dạng dữ liệu phản hồi thành công (Response - 200 OK):**

```json
{
  "code": 200,
  "message": "Fetched all bank account successfully",
  "data": [
    {
      "id": 1,
      "accountNumber": "9704123456789",
      "balance": 500000.0000,
      "currency": "VND",
      "accountType": "CHECKING",
      "status": "ACTIVE",
      "createdAt": "2026-07-07T12:00:00",
      "customer": {
        "id": 1,
        "fullName": "Nguyen Van A",
        "email": "nguyenvana@gmail.com",
        "password": "$2a$10$X5R17i9g9...",
        "phoneNumber": "0912345678",
        "identityNumber": "123456789012"
      }
    }
  ]
}
```

### 7.4. API Mở Sổ Tiết kiệm [Mới]

* **URL:** `/api/v1/term-deposits/open`
* **Method:** `POST`
* **Mục đích:** Khấu trừ tiền tài khoản thanh toán để mở sổ tiết kiệm mới.
* **Yêu cầu xác thực:** Có (Yêu cầu Token Bearer)
* **Định dạng dữ liệu yêu cầu (Request Body):**

```json
{
  "bankAccountId": 1,
  "principal": 50000000.0000,
  "termMonths": 6,
  "interestRate": null,
  "depositDate": "2026-07-07"
}
```

* **Định dạng dữ liệu phản hồi thành công (Response - 200 OK):**

```json
{
  "code": 200,
  "message": "Open term deposit successfully",
  "data": {
    "id": 12,
    "principal": 50000000.0000,
    "interestRate": 4.50,
    "depositDate": "2026-07-07",
    "maturityDate": "2027-01-07",
    "termMonths": 6,
    "status": "ACTIVE",
    "settlementDate": null,
    "interestEarned": null,
    "totalAmountReturned": null,
    "bankAccountId": 1,
    "accountNumber": "9704123456789"
  }
}
```

### 7.5. API Tất toán Sổ Tiết kiệm [Mới]

* **URL:** `/api/v1/term-deposits/{id}/settle`
* **Method:** `POST`
* **Mục đích:** Tất toán sổ tiết kiệm đang hoạt động, hoàn trả gốc + lãi về tài khoản.
* **Yêu cầu xác thực:** Có (Yêu cầu Token Bearer)
* **Định dạng dữ liệu yêu cầu (Request Body - Tùy chọn):**

```json
{
  "settlementDate": "2027-01-07"
}
```

* **Định dạng dữ liệu phản hồi thành công (Response - 200 OK):**

```json
{
  "code": 200,
  "message": "Settle term deposit successfully",
  "data": {
    "id": 12,
    "principal": 50000000.0000,
    "interestRate": 4.50,
    "depositDate": "2026-07-07",
    "maturityDate": "2027-01-07",
    "termMonths": 6,
    "status": "SETTLED",
    "settlementDate": "2027-01-07",
    "interestEarned": 1115753.4247,
    "totalAmountReturned": 51115753.4247,
    "bankAccountId": 1,
    "accountNumber": "9704123456789"
  }
}
```

---

# 8. Đặc tả Cơ sở dữ liệu (Database Specification)

Cơ sở dữ liệu của hệ thống được đặt tên là `core_banking` với công cụ lưu trữ dữ liệu quan hệ MySQL.

### 8.1. Các bảng Cơ sở Dữ liệu

#### Bảng: `customers` (Quản lý hồ sơ Khách hàng)

* **Khóa chính:** `id` (BIGINT, AUTO_INCREMENT)
* **Cấu trúc:** Giữ nguyên (xem mục 8 cũ).

#### Bảng: `bank_accounts` (Quản lý tài khoản thanh toán)

* **Khóa chính:** `id` (BIGINT, AUTO_INCREMENT)
* **Cấu trúc:** Giữ nguyên (xem mục 8 cũ).

#### Bảng: `term_deposits` (Quản lý sổ tiết kiệm) [Mới]

* **Khóa chính:** `id` (BIGINT, AUTO_INCREMENT)
* **Khóa ngoại:** `bank_account_id` (Tham chiếu tới bảng `bank_accounts(id)`)
* **Các cột:**
  | Tên cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
  | :--- | :--- | :--- | :--- |
  | `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Mã định danh sổ tiết kiệm |
  | `principal` | DECIMAL(19,4) | NOT NULL | Số tiền gốc gửi tiết kiệm |
  | `interest_rate` | DECIMAL(5,2) | NOT NULL | Lãi suất cam kết ban đầu (%/năm) |
  | `deposit_date` | DATE | NOT NULL | Ngày mở sổ tiết kiệm |
  | `maturity_date` | DATE | NOT NULL | Ngày đáo hạn sổ tiết kiệm |
  | `term_months` | INT | NOT NULL | Kỳ hạn gửi tiết kiệm (tháng) |
  | `status` | VARCHAR(20) | NOT NULL | Trạng thái sổ: ACTIVE, SETTLED |
  | `settlement_date` | DATE | | Ngày thực tế thực hiện tất toán |
  | `interest_earned` | DECIMAL(19,4) | | Số tiền lãi tính toán thực nhận |
  | `total_amount_returned` | DECIMAL(19,4) | | Tổng tiền gốc và lãi hoàn trả (Gốc + Lãi) |
  | `bank_account_id` | BIGINT | NOT NULL, FOREIGN KEY | Tài khoản thanh toán nhận tiền hoàn |

### 8.2. Sơ đồ Quan hệ Thực thể (Mermaid Entity Relationship Diagram)

```mermaid
erDiagram
    CUSTOMERS ||--o{ BANK_ACCOUNTS : "sở hữu"
    BANK_ACCOUNTS ||--o{ TERM_DEPOSITS : "trích tiền / nhận hoàn"
    
    CUSTOMERS {
        BIGINT id PK "Mã khách hàng"
        VARCHAR_100 full_name "Họ tên"
        VARCHAR_100 email UK "Email đăng nhập"
        VARCHAR_100 password "Mật khẩu BCrypt"
        VARCHAR_20 phone_number UK "Số điện thoại"
        VARCHAR_20 identity_number UK "Số CMND/CCCD"
        DATE date_of_birth "Ngày sinh"
        VARCHAR_255 address "Địa chỉ"
        VARCHAR_20 status "ACTIVE, INACTIVE, BLOCKED"
        VARCHAR_255 role "CUSTOMER, ADMIN"
    }
    
    BANK_ACCOUNTS {
        BIGINT id PK "Mã tài khoản thanh toán"
        VARCHAR_50 account_number UK "Số tài khoản"
        DECIMAL_19_4 balance "Số dư khả dụng"
        VARCHAR_10 currency "Đơn vị tiền tệ"
        VARCHAR_20 account_type "CHECKING, SAVINGS, CREDIT"
        VARCHAR_20 status "ACTIVE, LOCKED, CLOSED"
        DATETIME created_at "Ngày giờ khởi tạo"
        BIGINT customer_id FK "Khách hàng sở hữu"
    }
    
    TERM_DEPOSITS {
        BIGINT id PK "Mã sổ tiết kiệm"
        DECIMAL_19_4 principal "Số tiền gốc gửi"
        DECIMAL_5_2 interest_rate "Lãi suất kỳ hạn gửi"
        DATE deposit_date "Ngày gửi tiết kiệm"
        DATE maturity_date "Ngày đáo hạn sổ"
        INT term_months "Kỳ hạn gửi (tháng)"
        VARCHAR_20 status "Trạng thái (ACTIVE, SETTLED)"
        DATE settlement_date "Ngày tất toán thực tế"
        DECIMAL_19_4 interest_earned "Tiền lãi thu được"
        DECIMAL_19_4 total_amount_returned "Tổng tiền gốc + lãi trả về"
        BIGINT bank_account_id FK "Tài khoản thanh toán nguồn"
    }
```

---

# 9. Quy tắc Nghiệp vụ (Business Rules)

Hệ thống Core Banking tuân thủ nghiêm ngặt các quy tắc nghiệp vụ sau:

* **BR-001 đến BR-007:** Giữ nguyên (xem mục 9 cũ).
* **BR-008 (Tính lãi suất không kỳ hạn mặc định):** Mức lãi suất không kỳ hạn dùng để tính phạt rút trước hạn và tính
  lãi quá hạn được cố định mặc định là `0.1%/năm` (tương ứng hệ số `0.001` trong công thức tính toán).
* **BR-009 (Phân loại lãi suất theo kỳ hạn mặc định):** Nếu không chỉ định lãi suất rõ ràng khi mở sổ, lãi suất được gán
  tự động dựa trên kỳ hạn gửi:
    * Kỳ hạn 1 tháng: `3.0%/năm`
    * Kỳ hạn 6 tháng: `4.5%/năm`
    * Kỳ hạn 12 tháng: `5.5%/năm`
    * Các kỳ hạn khác: Mặc định `3.0%/năm`.
* **BR-010 (Quy tắc tất toán trước hạn):** Nếu sổ được tất toán trước ngày đáo hạn dù chỉ 1 ngày (
  `settlement_date < maturity_date`), toàn bộ số tiền lãi sẽ được tính lại từ đầu dựa trên số ngày thực tế gửi nhân với
  mức lãi suất không kỳ hạn (`0.1%/năm`).

    * Nếu `settlementDate < maturityDate`:

```text
Tiền lãi
= Tiền gốc × (Lãi suất không kỳ hạn / 100) × (Số ngày gửi thực tế / 365)
```

Trong đó:

```text
Số ngày gửi thực tế
= settlementDate − depositDate
```

* **BR-011 (Quy tắc tất toán đúng hạn và quá hạn):** Nếu sổ tất toán đúng ngày đáo hạn hoặc trễ hơn (
  `settlement_date >= maturity_date`):
    * Lãi trong hạn được tính cho khoảng thời gian gửi cam kết gốc (từ ngày gửi đến ngày đáo hạn) dựa trên lãi suất kỳ
      hạn gốc.
    * Số ngày gửi vượt quá hạn (quá hạn) được tính thêm lãi suất bổ sung theo mức lãi suất không kỳ hạn (`0.1%/năm`).
    * Tổng tiền lãi thực trả là tổng cộng của lãi trong hạn và lãi quá hạn.

* Nếu `settlementDate >= maturityDate`:

**Lãi trong hạn**

```text
Lãi trong hạn
= Tiền gốc × (Lãi suất kỳ hạn / 100) × (Số ngày trong hạn / 365)
```

Trong đó:

```text
Số ngày trong hạn
= maturityDate − depositDate
```

**Lãi quá hạn**

```text
Lãi quá hạn
= Tiền gốc × (Lãi suất không kỳ hạn / 100) × (Số ngày quá hạn / 365)
```

Trong đó:

```text
Số ngày quá hạn
= settlementDate − maturityDate
```

**Tổng tiền lãi**

```text
Tổng tiền lãi
= Lãi trong hạn + Lãi quá hạn
```

**Tổng tiền nhận**

```text
Tổng tiền nhận
= Tiền gốc + Tổng tiền lãi
```

* **BR-012 (Cơ sở tính toán ngày trong năm):** Cơ sở lịch tính lãi được quy chuẩn mặc định là `365 ngày` trong một năm
  để chia tỷ lệ lãi suất ngày.
* **BR-013 (Ngăn chặn tất toán trùng lặp):** Sổ tiết kiệm sau khi đã được tất toán (`status = SETTLED`) sẽ bị khóa vĩnh
  viễn. Bất kỳ yêu cầu tất toán lại nào trên cùng một sổ tiết kiệm phải bị từ chối ngay lập tức và trả về lỗi Bad
  Request (400) kèm thông điệp `"Sổ tiết kiệm đã được tất toán trước đó"`.

---

# 10. Yêu cầu Phi chức năng (Non-functional Requirements)

* **Hiệu năng:** API mở và tất toán sổ tiết kiệm phải xử lý nhanh chóng trong thời gian dưới 50ms cho các giao dịch nội
  bộ.
* **Bảo mật:**
    * Ngăn chặn người dùng chưa xác thực thực hiện các thao tác mở hoặc tất toán sổ tiết kiệm thông qua cơ chế kiểm tra
      Token JWT.
    * Chỉ cho phép người dùng sở hữu tài khoản liên kết (hoặc ADMIN) thực hiện tất toán sổ tiết kiệm tương ứng (bảo mật
      mức bản ghi).
* **Độ tin cậy:** Các giao dịch liên quan đến biến động số dư tài khoản thanh toán và cập nhật trạng thái sổ tiết kiệm
  bắt buộc phải được bao bọc trong một Giao dịch cơ sở dữ liệu (`@Transactional`) để đảm bảo tính toàn vẹn Acid (hoặc
  thành công toàn bộ, hoặc rollback toàn bộ khi xảy ra lỗi).

---

# 11. Giao tiếp Bên ngoài (External Interfaces)

* Giữ nguyên (xem mục 11 cũ).

---

# 12. Xử lý Lỗi (Error Handling)

Hệ thống bổ sung các kịch bản lỗi sau vào hệ thống điều phối ngoại lệ tập trung:

* **Lỗi Sổ tiết kiệm đã tất toán (Business Exception - 400):** Khi gọi API tất toán cho một sổ mang trạng thái
  `SETTLED`. Phản hồi dạng:

```json
{
  "code": 400,
  "message": "Sổ tiết kiệm đã được tất toán trước đó",
  "data": null
}
```

* **Lỗi Ngày tất toán không hợp lệ (Business Exception - 400):** Khi ngày tất toán thực tế được cung cấp nằm trước ngày
  mở sổ tiết kiệm (`settlementDate.isBefore(depositDate)`). Trả về thông điệp
  `"Settlement date cannot be before deposit date"`.

---

# 13. Yêu cầu Bảo mật (Security Requirements)

* Giữ nguyên (xem mục 13 cũ).

---

# 14. Cấu hình (Configuration)

* Giữ nguyên (xem mục 14 cũ).

---

# 15. Ghi log và Giám sát (Logging & Monitoring)

* Giữ nguyên (xem mục 15 cũ).

---

# 16. Triển khai (Deployment)

* Giữ nguyên (xem mục 16 cũ).

---

# 17. Ma trận Truy vết (Traceability Matrix)

| Mô-đun mã nguồn                                                        | Điểm cuối API                              | Bảng Cơ sở dữ liệu               | Mã yêu cầu chức năng (FR ID) |
|:-----------------------------------------------------------------------|:-------------------------------------------|:---------------------------------|:----------------------------:|
| `AuthController`, `AuthService`, `CustomerRepository`                  | `/api/v1/auth/register` (POST)             | `customers`                      |          **FR-001**          |
| `AuthController`, `AuthService`, `CustomerRepository`                  | `/api/v1/auth/login` (POST)                | `customers`                      |          **FR-002**          |
| `BankAccountController`, `BankAccountRepository`                       | `/api/v1/bankAccounts` (GET)               | `bank_accounts`, `customers`     |          **FR-003**          |
| `TermDepositController`, `TermDepositService`, `TermDepositRepository` | `/api/v1/term-deposits/open` (POST)        | `term_deposits`, `bank_accounts` |          **FR-004**          |
| `TermDepositController`, `TermDepositService`, `TermDepositRepository` | `/api/v1/term-deposits/{id}/settle` (POST) | `term_deposits`, `bank_accounts` |          **FR-005**          |

---

# 18. Rủi ro và Nợ kỹ thuật (Risks & Technical Debt)

* Giữ nguyên các lỗi bảo mật của phiên bản 1.0 (xem mục 18 cũ).
* **Nợ kỹ thuật mới phát sinh:** Hệ thống đã tách biệt nghiệp vụ lưu ký sổ tiết kiệm qua lớp Service (
  `TermDepositService`), tuy nhiên phân hệ cũ `BankAccountController` vẫn trực tiếp truy cập repository mà không có lớp
  Service tương ứng.

---

# 19. Đề xuất Cải tiến (Suggested Improvements)

* Giữ nguyên các cải tiến trước đó.
* **Đề xuất mới:** Thêm lịch sử biến động số dư và các giao dịch tài chính liên quan đến hoạt động mở và tất toán sổ
  tiết kiệm để phục vụ kiểm toán tài chính (Audit trail) tốt hơn.
