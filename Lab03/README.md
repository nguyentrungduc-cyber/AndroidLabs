# Lab 03 – Broadcast Receiver

> Đề: `Lab03_BroadcastReceiver.pdf` (tiêu đề trong PDF ghi LAB 04 / LAB 06, nội dung là Broadcast Receiver)

## Cấu trúc

```
app/src/main/java/vn/edu/uit/lab03/
├── MainActivity.kt                  ← menu điều hướng
├── bai1/Bai1Activity.kt             ← Bài 1: nhận SMS, receiver đăng ký bằng code
├── bai2/PowerStateChangeReceiver.kt ← Bài 2: cắm/rút sạc, receiver đăng ký trong Manifest
└── bai4/
    ├── SmsReceiver.kt               ← nghe SMS "are you ok?" (đăng ký trong Manifest)
    └── EmergencyActivity.kt         ← giao diện trả lời khẩn cấp + Auto Response
```

## Tiến độ

| Bài | Nội dung | Trạng thái |
|-----|----------|------------|
| 1 | Nhận tin nhắn → Toast + hiện SĐT/nội dung | ✅ |
| 2 | Cắm/rút sạc → Toast (receiver trong Manifest) | ✅ |
| 4 | Trả lời tin nhắn khẩn cấp | ⏳ còn 2 `TODO` theo đề (SV tự làm) |

Hai `TODO` của Bài 4:
1. `SmsReceiver.kt` – nhánh `!EmergencyActivity.isRunning`: start lại Activity + truyền danh sách SĐT.
2. `EmergencyActivity.kt` – `initVariables()`: nhận danh sách SĐT từ Intent rồi gọi `processReceiveAddresses`.

## Cách test trên emulator

- **SMS** (Bài 1, 4): nút `⋯` cạnh emulator (Extended controls) → **Phone** → Send message. Bài 4 gửi nội dung có chứa `are you ok?`.
- **Sạc** (Bài 2): Extended controls → **Battery** → đổi *Charger connection*.
- Lần đầu mở Bài 1/Bài 4 sẽ hiện hộp thoại xin quyền SMS → bấm **Allow**.
