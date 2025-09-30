import java.time.LocalDate;
import java.util.ArrayList;

public class VIPOrder extends Order{

    public VIPOrder(String deliveryAddress, String name, Customer orderCustomer, ArrayList<OrderItem> orders, PaymentType paymentType) {
        super(deliveryAddress, name, orderCustomer, orders, paymentType);
        calculateTotalPrice();
    }

    @Override
    public void calculateTotalPrice() {
        int sum = 0;

        if (this.getOrderCustomer() == null || this.getOrders() == null){
            return;
        } else if (this.getOrderCustomer().getCustomerType().equals(CustomerType.REGULAR)){
            throw new RuntimeException("Not a Vip customer ,you don't have a discount");
        }

        for (OrderItem item : this.getOrders()) {
            sum += item.getItemPrice();
        }

        if (this.getOrderCustomer().getCustomerDiscount() != null){
            sum -= this.getOrderCustomer().getCustomerDiscount();
        }

        this.setOrderTotalPrice(sum);
    }
}
