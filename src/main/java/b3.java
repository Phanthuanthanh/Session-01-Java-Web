//Input
//username (String): tên đăng nhập của người dùng
//foodName (String): tên món ăn (ví dụ: “Mì xào bò”)
//quantity (int): số lượng món cần gọi, phải > 0
//Dữ liệu lấy thêm từ hệ thống:
//Giá món ăn (từ InventoryRepository)
//Số lượng tồn kho hiện tại
//Số dư tài khoản người dùng (từ UserAccountRepository)
//Output
//Trường hợp thành công
//status: SUCCESS
//message: “Đặt món thành công”
//data:
//foodName: tên món
//quantity: số lượng đã đặt
//totalPrice: tổng tiền đã trừ
//remainingBalance: số dư còn lại