package btth.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PlaySessionService {

    private AlertService alertService;

    public PlaySessionService(@Qualifier("popupAlert") AlertService alertService) {
        this.alertService = alertService;
    }

    public void checkBalance(String username, double balance) {

        if (username == null || username.isEmpty()) {
            System.out.println("Lỗi: username không hợp lệ");
            return;
        }

        if (balance < 0) {
            System.out.println("Lỗi: số dư không hợp lệ");
            return;
        }

        if (balance < 5000) {
            alertService.alert(username);
        } else {
            System.out.println("Tài khoản còn đủ tiền");
        }
    }
}