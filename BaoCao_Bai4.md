# Bài 4: Form Đăng ký Nhà bán hàng 3 bước (Wizard Form)

## Phần 1 – Phân tích & Đề xuất đa giải pháp

### Bài toán
RikkeiMall cần form đăng ký mở gian hàng gồm ~50 trường, chia 3 bước:
- **Bước 1**: Thông tin cá nhân → Bấm "Tiếp"
- **Bước 2**: Thông tin Gian hàng → Bấm "Tiếp"
- **Bước 3**: Xác nhận & bấm "Hoàn tất" → Lưu DB **1 lần duy nhất**

**Vấn đề cốt lõi**: Dữ liệu Bước 1 phải "sống sót" qua Bước 2 để dồn lại ở Bước 3.

---

### Giải pháp 1: `<input type="hidden">` (Client-side)

- Dữ liệu Bước 1 được nhúng vào form Bước 2 dưới dạng các thẻ `<input type="hidden">`.
- Khi submit Bước 2, cả data cũ + mới gửi lên Server.
- Server **không cần giữ gì trong RAM** – data đi qua lại giữa Client ↔ Server.

### Giải pháp 2: `@SessionAttributes` (Server-side)

- Gắn `@SessionAttributes("sellerForm")` trên Controller.
- Spring tự động lưu object `sellerForm` vào **HttpSession** sau mỗi bước.
- Bước 3 lấy object đã đầy đủ data từ Session → lưu DB → **gọi `setComplete()` để xóa khỏi Session**.

---

## Phần 2 – So sánh & Lựa chọn

| Tiêu chí | `<input type="hidden">` | `@SessionAttributes` |
|---|---|---|
| **Bảo mật** | Kém – User bật F12 DevTools là sửa được value | Tốt – Data nằm trên Server, Client không thấy |
| **Độ phức tạp code** | Cao – Mỗi bước phải nhớ đặt `<input type="hidden">` cho **tất cả** field cũ | Thấp – Đặt annotation 1 lần ở đầu Controller |
| **Rủi ro phình RAM** | Không có – Data ở phía Client | Có – Nếu user bỏ ngang, data rác tồn đọng trong Session |

### Kết luận

**Chốt giải pháp: `@SessionAttributes`** (Giải pháp 2)

**Lý do:**
1. **Bảo mật** là ưu tiên số 1 – người dùng có thể mở DevTools (F12) sửa trực tiếp HTML hidden field để gian lận dữ liệu.
2. **Code đơn giản** hơn nhiều – chỉ cần 1 annotation `@SessionAttributes` ở đầu class thay vì rải `<input type="hidden">` khắp nơi.
3. **Rủi ro phình RAM** được giải quyết triệt để bằng cách gọi `SessionStatus.setComplete()` ngay sau khi lưu DB thành công ở Bước 3, kết hợp cấu hình **session timeout** trên server để tự dọn session của những user bỏ ngang.
