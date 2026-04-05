package btth.service;

import org.springframework.stereotype.Component;

@Component("popupAlert")
public class PopupAlertService implements AlertService {

    public void alert(String username) {
        System.out.println("Popup cảnh báo (VIP): " + username);
    }
}