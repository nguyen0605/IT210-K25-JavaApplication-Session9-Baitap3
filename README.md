# Bài 3 - Ghi nhớ "Chế độ Ban đêm"

## Phân tích I/O và thiết kế

Công cụ cần dùng là `Cookie`, vì theme phải được lưu ít nhất 30 ngày và vẫn còn sau khi người dùng tắt trình duyệt hoặc tắt máy.

Không dùng `Session` vì session là dữ liệu tạm phía server, thường hết hạn theo phiên làm việc hoặc idle timeout. Nếu dùng session cho theme của nhiều người dùng trong 30 ngày thì server phải giữ dữ liệu không cần thiết.

## Chống bẫy XSS

Bật cờ `HttpOnly` cho cookie để JavaScript không đọc được cookie qua `document.cookie`.
Ngoài ra, server không tin tuyệt đối dữ liệu cookie gửi lên. Giá trị theme được whitelist, chỉ nhận `light` hoặc `dark`.

Trong môi trường HTTPS thật nên bật thêm `Secure`. Bài này để `secure(false)` để chạy được trên HTTP local/Tomcat khi học.

## API

- `POST /change-theme`: ghi cookie theme sống 30 ngày, có `HttpOnly`.
- `GET /`: đọc cookie theme từ client, chuẩn hóa giá trị rồi đưa vào `Model`.

## Cách chạy

Đây là project Spring MVC thuần dạng WAR, không dùng Spring Boot.

```powershell
.\gradlew.bat build
```

Deploy file WAR trong `build/libs` lên Tomcat 10 trở lên.
