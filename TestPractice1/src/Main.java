import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OrderItem ball = new OrderItem("baseball",90);
        OrderItem doll = new OrderItem("barbidoll",50);
        OrderItem candy = new OrderItem("lalypop",10);
        OrderItem candy1 = new OrderItem("lalypop",10);
        OrderItem candy2 = new OrderItem("candyOnStick",10);

        Present dress = new Present("dress");
        Present dress2 = new Present("another dress");

        Gift<Present> anotherdress = new Gift<>(dress2.getName());
        Gift<Present> dress1 = new Gift<>(dress.getName());

        ArrayList<OrderItem> orderItems = new ArrayList<>();
        ArrayList<OrderItem> customerFavoriteList = new ArrayList<>();

        Customer customer1 = new Customer(null,CustomerType.REGULAR,"Lod","customer1@gmail.com",customerFavoriteList,"Rachel",null,"Bekaya");
        Customer customer2 = new Customer(10,CustomerType.VIP,"Lod","customer2@gmail.com",customerFavoriteList,"Sara",dress1,"Aman");

        orderItems.add(ball);
        orderItems.add(doll);
        orderItems.add(doll);
        orderItems.add(candy);
        orderItems.add(candy1);

//        try {
//            VIPOrder firstVIPOrder = new VIPOrder("lod","firstVIPOrder",customer2,orderItems,PaymentType.CREDITCARD);
//            System.out.println(firstVIPOrder.getOrderTotalPrice());
//        } catch (RuntimeException e) {
//            System.out.println(e.getMessage());
//        }

        RegularOrder firstOrder = new RegularOrder("lod","firstOrder",customer1,orderItems,PaymentType.CASH);
//        System.out.println(firstOrder.getOrderTotalPrice());



        System.out.println();
        customer1.addFavoriteItem(candy2);


        for (OrderItem item : customer1.getFavoriteItems()){
            System.out.println(item.getItemName());
        }

        System.out.println();

        customer1.removeFavoriteItem(candy2);

        for (OrderItem item : customer1.getFavoriteItems()){
            System.out.println(item.getItemName());
        }


    customer1.takeGift(anotherdress);
        customer1.openGift();
    System.out.println(customer1.getGift().getName());



    }
}