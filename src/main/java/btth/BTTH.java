package btth;

import btth.config.AppConfig;
import btth.service.PlaySessionService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/*
INPUT:
- username (String): tên người dùng
- balance (double): số dư tài khoản

OUTPUT:
- Nếu balance < 5000 → hiển thị cảnh báo (popup hoặc âm thanh)
- Nếu dữ liệu không hợp lệ → in log lỗi, không crash hệ thống

DI sử dụng:
- Constructor Injection
→ Vì dependency rõ ràng, dễ test và đảm bảo object luôn được khởi tạo đầy đủ
*/
public class BTTH {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        PlaySessionService service =
                context.getBean(PlaySessionService.class);

        service.checkBalance("player1", 3000);
        service.checkBalance("player2", 10000);
        service.checkBalance("", 3000);
        service.checkBalance("player3", -100);
    }
}