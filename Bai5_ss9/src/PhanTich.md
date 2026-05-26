# Phân tích: JSON Log vs Text Log trong hệ thống ELK/Datadog

## 1. Khả năng truy vấn và phân tích dữ liệu
JSON log cho phép biểu diễn log dưới dạng key-value (ví dụ: level, timestamp, requestId, errorCode), giúp các hệ thống như ELK hoặc Datadog dễ dàng parse và indexing từng trường.
Ngược lại, text log phải dùng regex để tách dữ liệu, dễ sai và hiệu năng thấp.

## 2. Hỗ trợ visualization và alerting realtime
Với JSON log, các công cụ monitoring có thể trực tiếp tạo dashboard (theo requestId, error rate, latency).
Text log không có cấu trúc ổn định nên việc tổng hợp số liệu hoặc tạo biểu đồ gần như không khả thi hoặc rất hạn chế.