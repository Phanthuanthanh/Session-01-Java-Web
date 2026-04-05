/**
 * SO SÁNH GIẢI PHÁP DI - CYBER CENTER
 * * | Tiêu chí | Constructor Injection (Chọn) | Field Injection (@Autowired) |
 * |----------|-----------------------------|------------------------------|
 * | An toàn  | Cao (Dùng được 'final')      | Thấp (Dễ bị Null/Thay đổi)   |
 * | Test     | Dễ (Không cần Spring)       | Khó (Bắt buộc dùng Spring)   |
 * | Rõ ràng  | Hiển thị ngay ở Constructor | Bị ẩn bên trong Class        |
 * * CHỐT: Dùng Constructor Injection.
 * LÝ DO: Đảm bảo Service luôn đủ phụ thuộc mới chạy, dễ xử lý "bẫy" mất kết nối SMS bằng Unit Test
 */