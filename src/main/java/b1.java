//public class RechargeService {
//    private PaymentGateway gateway;
//
//    public RechargeService() {
//  Class tự khởi tạo InternalPaymentGateway → vi phạm IoC vì không nhận dependency từ bên ngoài
//  Làm hệ thống bị phụ thuộc cứng → muốn đổi sang MoMo, ZaloPay phải sửa code, khó mở rộng
//        this.gateway = new InternalPaymentGateway();
//    }
//    public void processRecharge(String username, double amount) {
//  Phụ thuộc trực tiếp vào implementation đã bị fix cứng ở trên
//        gateway.pay(amount);
//
//        System.out.println("Nạp " + amount + " cho " + username);
//    }
//}