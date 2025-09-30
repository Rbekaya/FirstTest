import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

abstract public class Order implements CalculateOrderTotalPrice {
    private Integer id;
    private String name;
    private String deliveryAddress;
    private ArrayList<OrderItem> orders;
    private Customer orderCustomer;
    private Integer orderTotalPrice;
    private PaymentType paymentType;
    private LocalDate orderDate;
    private static Integer counter = 0;

    public Order(String deliveryAddress, String name, Customer orderCustomer, ArrayList<OrderItem> orders, PaymentType paymentType) {
        this.deliveryAddress = deliveryAddress;
        this.id = ++counter;
        this.name = name;
        this.orderCustomer = orderCustomer;
        this.orderDate = LocalDate.now();
        this.orders = orders;
        this.paymentType = paymentType;
        updateCustomerFavoriteList();
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Customer getOrderCustomer() {
        return orderCustomer;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public ArrayList<OrderItem> getOrders() {
        return orders;
    }

    public Integer getOrderTotalPrice() {
        return orderTotalPrice;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setOrderTotalPrice(Integer orderTotalPrice) {
        this.orderTotalPrice = orderTotalPrice;
    }

    public void updateCustomerFavoriteList (){
        Map< String , Integer>  itemsMap = new HashMap<>();

        if (this.orderCustomer == null || this.orders == null){
            return;
        }

        for (OrderItem item: this.orders){

            if (itemsMap.containsKey(item.getItemName())){
                continue;
            }

            itemsMap.put(item.getItemName(), item.getId());
            this.orderCustomer.getFavoriteItems().add(item);
        }

    }

}