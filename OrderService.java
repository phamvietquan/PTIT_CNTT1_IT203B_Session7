package b6;

public class OrderService {

    private SalesChannelFactory factory;

    public OrderService(SalesChannelFactory factory){
        this.factory = factory;
    }

    public void processOrder(double amount){

        DiscountStrategy discount = factory.createDiscount();
        PaymentMethod payment = factory.createPayment();
        NotificationService notification = factory.createNotification();

        double finalAmount = discount.apply(amount);

        payment.pay(finalAmount);

        notification.send("Đơn hàng thành công");
    }
}
