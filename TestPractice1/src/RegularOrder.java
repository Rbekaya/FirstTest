import java.time.LocalDate;
import java.util.ArrayList;

public class RegularOrder extends Order {


    public RegularOrder(String deliveryAddress, String name, Customer orderCustomer, ArrayList<OrderItem> orders, PaymentType paymentType) {
        super(deliveryAddress, name, orderCustomer, orders, paymentType);
        calculateTotalPrice();
    }

    @Override
    public void calculateTotalPrice() {
        int sum =0;

        for (OrderItem item : this.getOrders()){
            sum += item.getItemPrice();
        }

        this.setOrderTotalPrice(sum);
    }
}
