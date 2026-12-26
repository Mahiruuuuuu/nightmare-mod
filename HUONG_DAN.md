# Nightmare - Đêm Kinh Hoàng (Fabric, Minecraft Java 26.1.2)

Lưu ý: mã nguồn này CHƯA được build hay chơi thử. Nếu build báo lỗi, hãy gửi lại đoạn log lỗi.

## Build ra file .jar
Cách 1 (trên máy): cài JDK 25, giải nén, mở terminal trong thư mục và chạy
- Windows: `gradlew.bat build`
- macOS/Linux: `./gradlew build`
File mod nằm ở `build/libs/` (lấy file không có đuôi `-sources`).

Cách 2 (GitHub, không cần cài gì): tạo repository, tải toàn bộ file lên (gồm cả thư mục ẩn `.github`),
mở tab Actions, đợi build xong rồi tải `nightmare-jar`.

## Cài đặt
Cài Fabric Loader cho 26.1.2, bỏ Fabric API và file mod vào thư mục `mods`. Chơi độ khó khác Hoà bình.

## Quái vật (lệnh: /summon nightmare:<tên>)
| Tên lệnh | Quái | Kỹ năng |
|---|---|---|
| watcher | Kẻ Đứng Nhìn | Chỉ di chuyển khi bạn không nhìn; phủ bóng tối |
| spider_head | Nhện Đầu Người | Leo tường, vồ, gây độc |
| bride | Cô Dâu Than Khóc | Tiếng thét đẩy lùi, choáng, suy yếu |
| butcher | Đồ Tể | Móc xích kéo người chơi lại, làm chậm |
| devourer | Miệng Đói | Lao tới, cắn hút máu hồi phục |
| shadow | Bóng Ma | Dịch chuyển ra sau lưng, làm mù |
| brood | Thây Mẹ | Đẻ bàn tay bò; vỡ ra thêm khi chết |
| hand | Bàn Tay Bò | Leo tường, nhảy bám theo |
| demon | Quỷ Trăng Máu (trùm) | Nhấc bổng, héo tàn, gọi bầy tay |

## Không khí
Viền tối màn hình, tro bay, tiếng thì thầm, bóng tối ập đến bất chợt, tim đập nhanh khi quái ở gần,
hù mặt quỷ khi bị tấn công (tối đa 30 giây một lần), trăng máu mỗi đêm thứ 3 (bộ đếm tính lại khi mở lại game).

Cảnh báo: có hình ảnh và âm thanh giật mình.
