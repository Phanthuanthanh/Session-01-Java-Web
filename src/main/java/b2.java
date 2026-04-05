//Trong Spring Framework, mặc định @Component tạo Bean theo Singleton scope
//→ toàn bộ hệ thống chỉ có 1 instance duy nhất của PlaySession
//Vì tất cả máy đều dùng chung instance này nên biến playTime bị chia sẻ toàn cục
//→ khi 1 máy cộng thời gian thì máy khác cũng bị ảnh hưởng dẫn đến tính tiền sai