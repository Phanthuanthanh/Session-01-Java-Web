package btth.service;

import org.springframework.stereotype.Component;

@Component("soundAlert")
public class SoundAlertService implements AlertService {

    public void alert(String username) {
        System.out.println("Âm thanh cảnh báo (Thường): " + username);
    }
}