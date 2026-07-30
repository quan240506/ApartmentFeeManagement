

 ## Giới thiệu

Apartment Fee Management là phần mềm quản lý thu phí dịch vụ căn hộ được xây dựng bằng ngôn ngữ Java nhằm hỗ trợ ban quản lý chung cư trong việc quản lý thông tin căn hộ, các loại phí dịch vụ, lập khoản thu, thanh toán và thống kê doanh thu.

Phần mềm giúp đơn giản hóa quy trình quản lý, giảm sai sót khi tính phí và theo dõi tình trạng thanh toán của từng căn hộ.

---
  ## Tài khoản đăng nhập
  Tài khoản:admin
  Mật khẩu:123456
 
 ## Chức năng chính

- Đăng nhập hệ thống
- Quản lý căn hộ
- Quản lý cư dân
- Quản lý các loại phí dịch vụ
- Lập khoản thu
- Thanh toán các khoản thu
- Thống kê doanh thu và tình trạng thanh toán
- Lưu trữ dữ liệu bằng XML

---

 ## Công nghệ sử dụng

- Java
- Java Swing
- Apache NetBeans IDE
- XML (XMLEncoder/XMLDecoder)

---

## Cấu trúc dự án

```
ApartmentFeeManagement
│
├── src
│   ├── manager
│   ├── model
│   ├── storage
│   ├── util
│   ├── view
│   └── Main.java
│
├── data
│
├── nbproject
│
├── build.xml
└── manifest.mf
```

---

 Các module

# Apartment
Quản lý thông tin căn hộ.

# Resident
Quản lý cư dân sinh sống trong căn hộ.

# Service Fee
Quản lý các loại phí dịch vụ như:

- Phí quản lý
- Tiền điện
- Tiền nước
- Phí gửi xe máy
- Phí gửi ô tô
- Phí vệ sinh

# Charge
Lập khoản thu cho từng căn hộ dựa trên loại phí và số lượng sử dụng.

# Payment
Thanh toán các khoản thu và cập nhật trạng thái hóa đơn.

# Statistics
Thống kê tổng số khoản thu, doanh thu và các khoản chưa thanh toán.

---


## Dữ liệu

Dữ liệu của hệ thống được lưu dưới dạng các tệp XML:

- apartments.xml
- residents.xml
- servicefees.xml
- charges.xml
- payments.xml
- users.xml

---

## Mục tiêu

- Quản lý thông tin tập trung.
- Hỗ trợ tính phí nhanh chóng.
- Theo dõi tình trạng thanh toán của từng căn hộ.
- Hạn chế sai sót trong quản lý.
- Hỗ trợ thống kê và báo cáo.

---

## Tác giả

**Đặng Minh Quân**
**Lương Đức Toản**
**Vũ Đình Mạnh**
Sinh viên ngành Công nghệ thông tin

Đồ án môn Lập trình hướng đối tượng (Java)
