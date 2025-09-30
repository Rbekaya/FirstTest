public class OrderItem {
    private Integer id;
    private String itemName;
    private Integer itemPrice;
    private static Integer counter = 0;

    public OrderItem(String itemName, Integer itemPrice) {
        this.id = ++counter;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public Integer getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public Integer getItemPrice() {
        return itemPrice;
    }

}