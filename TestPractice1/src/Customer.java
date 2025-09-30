import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Customer {
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String deliveryAddress;
    private CustomerType customerType; //VIP/REGULAR
    private Integer customerDiscount;
    private ArrayList<OrderItem> favoriteItems;
    private Gift gift;
    private static Integer counter = 0;

    public Customer(Integer customerDiscount, CustomerType customerType, String deliveryAddress, String email, ArrayList<OrderItem> favoriteItems, String firstName, Gift gift, String lastName) {
        this.customerDiscount = customerDiscount;
        this.customerType = customerType;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
        this.favoriteItems = favoriteItems;
        this.firstName = firstName;
        this.gift = gift;
        this.id = ++counter;
        this.lastName = lastName;
    }

    public Integer getCustomerDiscount() {
        return customerDiscount;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<OrderItem> getFavoriteItems() {
        return favoriteItems;
    }

    public String getFirstName() {
        return firstName;
    }

    public Gift getGift() {
        return gift;
    }

    public Integer getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFavoriteItems(ArrayList<OrderItem> favoriteItems) {
        this.favoriteItems = favoriteItems;
    }

    public void setGift(Gift gift) {
        this.gift = gift;
    }

    public void addFavoriteItem(OrderItem favoriteItemToAdd){
        Map<String , Integer> exsistingItems = new HashMap<>();

        for (OrderItem item : this.getFavoriteItems()){
            exsistingItems.put(item.getItemName(), item.getId());
        }

        if (exsistingItems.containsKey(favoriteItemToAdd.getItemName())){
            return;
        }
        this.getFavoriteItems().add(favoriteItemToAdd);
    }

    public void removeFavoriteItem(OrderItem favoriteItemToRemove) {
        for (OrderItem item : this.getFavoriteItems()) {
            if (item.getItemName() == favoriteItemToRemove.getItemName()) {
                this.getFavoriteItems().remove(favoriteItemToRemove);
                break;
            }
        }
    }

    public void openGift (){
        if (this.gift != null){
            System.out.println("Congratulations! you got a new gift! Enjoy!");
        }
    }

    public void takeGift (Gift gift){
        this.gift = gift;

    }


}
