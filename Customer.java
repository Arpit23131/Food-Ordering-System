import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

abstract class Customer_function{
    abstract void function();
}
public class Customer extends Customer_function{
    Scanner s = new Scanner(System.in);
    public static ArrayList<Cart> cart = new ArrayList<>();
    private ArrayList<Cart> currentCart = new ArrayList<>();
    private ArrayList<Cart> OrderHistory = new ArrayList<>();
    private ArrayList<String> reviews = new ArrayList<>();
    private String CustomerType = null;
    static int TotalOrders = 0;
    void log_in(){
        System.out.println("Press '1' if you are a VIP customer | 0 if not");
        int type = s.nextInt();
        s.nextLine();
        if (type == 1){
            CustomerType = "VIP";
        }
        else if (type == 0){
            CustomerType = "Regular";
        }
        else{
            System.out.println("Invalid input....Try Again.");
            log_in();
        }
        System.out.print("Enter Your Email ID : ");
        String id = s.nextLine();
        System.out.print("Enter Password : ");
        String p = s.nextLine();


        String r = log(id,p);

        if (r.equals("You Are Logged In Successfully")) {
            function();
        }
        else {
            log_in();
        }
    }

    public static String log(String email, String password){
        if (email.equals(User.list.get(0)) && password.equals(User.list.get(1))){
            System.out.println("You Are Logged In Successfully");
            return "You Are Logged In Successfully";
        }
        else{
            System.out.println("Incorrect ID or Password. Try again....");
            return "Incorrect ID or Password. Try again....";
        }
    }

    static String payment;
    @Override
    void function() {
        System.out.println("Press '1' for View Menu");
        System.out.println("Press '2' for Place Order");
        System.out.println("Press '3' to Track Orders");
        System.out.println("Press '4' for Item Reviews");
        System.out.println("Press '5' to Exit");

        System.out.print("Your input : ");
        int input = s.nextInt();
        s.nextLine();

        switch (input){
            case 1:
                System.out.println("This is your Menu....");
                System.out.println();
                display();
                System.out.println();
                System.out.println("Do You Want to run GUI? Yes (1) | No (0)");
                System.out.println("Your input : ");
                int input__ = s.nextInt();
                s.nextLine();
                if (input__ == 1){
                    Admin.gui1();
                }
                task();
                function();
                break;
            case 2:
                System.out.println("This is your Menu....");
                System.out.println();
                display();
                System.out.println();
                addToCart();
                System.out.println();
                System.out.println("This is your cart -");
                Cart_display();
                System.out.println();
                int totalAmount = 0;
                for (Cart c : currentCart){
                    totalAmount +=c.getTotalPrice();
                }
                System.out.println("Total amount to pay : "+totalAmount+" Rs");
                System.out.println();
                System.out.println("Confirm Cart ? 'Y'- Yes | 'N' - No");
                String input_ = s.nextLine();
                if (!input_.equalsIgnoreCase("Y")){
                    edit_cart();
                }

                System.out.println("Select Payment Method : ");
                System.out.println("Press '1' for UPI");
                System.out.println("Press '2' for Cash On Delivery");
                int i_ = s.nextInt();
                s.nextLine();
//                String payment;
                if (i_ == 1){
                    payment = "UPI";
                }
                else{
                    payment = "Cash on delivery";
                }
                System.out.println(payment + "( "+ totalAmount + " Rs )");
                System.out.print("Enter Delivery Address : ");
                String address = s.nextLine();
                for (Cart c : currentCart){
                    c.setDeliveryAddress(address);
                }
                cart.addAll(currentCart);
                OrderHistory.addAll(cart);
                for (Cart c : currentCart) {
                    c.setCustomerType(CustomerType);
                }
                for (Cart c : currentCart){
                    Orders order = new Orders(User.list.get(0), c.getItemName(), c.getQuantity(), c.getPrice());
                    Orders.transfer_to_file(order,"Orders.txt");
                }
                System.out.println();
                Cart_display();
                System.out.println();
                currentCart.clear();
                System.out.println("Total amount to pay : "+totalAmount+" Rs");
                System.out.println();
                System.out.println("Order Placed.");
                System.out.println();
                function();
                break;
            case 3:
                System.out.println("You can view the status of your order here.");

                for (Cart c : cart){
                    System.out.println(c.itemName+"     "+c.quantity+"     "+c.price+"     "+c.requests+"     "+c.deliveryAddress+"     "+c.totalPrice+" Rs"+"     "+c.customerType+"     "+c.orderStatus);
                }
                System.out.println();
                System.out.println("Press '1' to Cancel order");
                System.out.println("Press '2' to view order history");
                System.out.println("Press '3' to go back");
                System.out.print("Your input : ");
                int i = s.nextInt();
                s.nextLine();
                switch (i){
                    case 1:
                        System.out.print("Enter the name of the item you want to cancel the order : ");
                        String in = s.nextLine();
                        //Iterator<Cart> iterator = cart.iterator();
                        for (Cart c : cart){
                            //while (iterator.hasNext()){
                            //Cart c = iterator.next();
                            if (c.itemName.equalsIgnoreCase(in)){
                                if(c.getOrderStatus().equalsIgnoreCase("completed") || c.getOrderStatus().equalsIgnoreCase("prepared") || c.getOrderStatus().equalsIgnoreCase("Processed") || c.getOrderStatus().equalsIgnoreCase("delivered") || c.getOrderStatus().equalsIgnoreCase("Out for delivery")){
                                    System.out.println("Sorry, This Item is prepared, So can't be Cancelled !!");
                                }
                                else{
//                                    iterator.remove();
                                    String s = "Canceled";
                                    c.setOrderStatus(s);
                                }
                            }
                        }
                        System.out.println("Your order -");
                        for (Cart c : cart){
                            System.out.println(c.itemName+"     "+c.quantity+"     "+c.price+"     "+c.requests+"     "+c.deliveryAddress+"     "+c.totalPrice+" Rs"+"     "+c.customerType+"     "+c.orderStatus);
                        }
                        break;
                    case 2:
                        System.out.println();
                        System.out.println("This is your order history -");
                        for (Cart c : OrderHistory){
                            System.out.println(c.itemName+"     "+c.quantity+"     "+c.price+"     "+c.requests+"     "+c.deliveryAddress+"     "+c.totalPrice);
                        }
                        System.out.println();
                        System.out.print("Do you want to re-order any item ? y - yes | n - no : ");
                        String inp_ = s.nextLine();
                        if (inp_.equalsIgnoreCase("y")){
                            System.out.print("Enter the name of the item you want to re-order : ");
                            String n = s.nextLine();
                            boolean itemFound = false;
                            for (Cart c : OrderHistory){
                                if (c.itemName.equalsIgnoreCase(n)){
                                    Cart item = new Cart(c.getItemName(), c.getQuantity(), c.getPrice(), c.getRequests(), c.getDeliveryAddress(), c.getTotalPrice(), c.getCustomerType(), c.getOrderStatus());
                                    Orders item_ = new Orders(User.list.get(0), c.getItemName(), c.getQuantity(), c.getPrice());
                                    cart.add(item);
                                    Orders.transfer_to_file(item_,"Orders.txt");
                                    itemFound = true;
                                    System.out.println("Ordered successfully");
                                }
                            }
                            if (!itemFound) {
                                System.out.println("Item not found.");
                            }
                        }
                        else {
                            function();
                        }
                        break;
                    case 3:
                        function();
                        break;
                }

                System.out.println();
                function();
            case 4:
                System.out.println("Press '1' to submit your review");
                System.out.println("Press '2' to view reviews");
                System.out.println("Press '3' to go back");
                System.out.print("Your input : ");
                int in = s.nextInt();
                s.nextLine();
                switch (in){
                    case 1:
                        System.out.println();
                        System.out.print("Enter the name of the item for which you want to write review : ");
                        String n = s.nextLine();
                        boolean itemFound = false;
                        for (items it : User.menu){
                            if (it.getItem().equalsIgnoreCase(n)){
                                System.out.print("Write your review : ");
                                String review = s.nextLine();
                                reviews.add(review);
                                System.out.println();
                                System.out.println("Your review Submitted Successfully");
                                System.out.println();
                                itemFound = true;
                            }
                        }
                        if (!itemFound){
                            System.out.println();
                            System.out.println("Item not found");
                            System.out.println();
                        }
                        function();
                        break;
                    case 2:
                        if (!reviews.isEmpty()){
                            System.out.println();
                            System.out.println("Here are all reviews -");
                            for (String review : reviews){
                                System.out.println(review);
                                System.out.println();
                            }
                        }
                        else{
                            System.out.println();
                            System.out.println("No reviews yet !!");
                            System.out.println();
                        }
                        function();
                        break;
                    case 3:
                        function();
                        break;
                }
                function();
                break;
            case 5:
                User u = new User();
                u.login_customer();
        }
    }
    public String check_availability(int id){
        for (items it : User.menu) {
            if (it.getId() == id) {
                return it.getAvailability();
            }
        }
        return "Item not found";
    }
    void addToCart(){
        boolean flag = true;
        while(flag){
            System.out.print("Enter the ID of the item you want to add to your cart or press '0' if you are done : ");
            int id = s.nextInt();
            s.nextLine();
            if (id == 0){
                flag = false;
            }
            else{
                String name = null;
                int price = 0;
                String availability = check_availability(id);

                for (items it : User.menu){
                    if (it.getId() == id){
                        name = it.getItem();
                        price = it.getPrice();
                        //availability = it.getAvailability();
                    }
                }

                if (name == null) {
                    System.out.println("Item not found.");
                    continue;
                }

                if ("Out of stock".equalsIgnoreCase(availability)) {
                    System.out.println();
                    System.out.println("Item is Out of stock.");
                    System.out.println();
                    continue;
                }

                System.out.print("Enter quantity for "+name+" : ");
                int quantity = s.nextInt();
                s.nextLine();

                int tPrice = price*quantity;

                System.out.print("Any Special Request : ");
                String req = s.nextLine();

                String add = "-";

                String status = "Order Received";

                Cart item = new Cart(name, quantity, price, req, add, tPrice, CustomerType, status);
                currentCart.add(item);
                TotalOrders++;
            }
        }

    }
    void edit_cart(){
        System.out.println("Press '1' to modify quantities");
        System.out.println("Press '2' to Remove items");
        System.out.println("Press '3' to add more items");

        System.out.print("Your choice : ");
        int choice = s.nextInt();
        s.nextLine();

        switch (choice){
            case 1:
                System.out.print("Enter the name of the item for which you want to modify quantity : ");
                String item = s.nextLine();

                boolean itemFound = false;
                for (Cart c : cart){
                    if (c.getItemName().equalsIgnoreCase(item)){
                        itemFound = true;
                        System.out.print("Enter updated quantity : ");
                        int quantity = s.nextInt();
                        s.nextLine();
                        c.setQuantity(quantity);
                        int updatedPrice = quantity*c.price;
                        c.setTotalPrice(updatedPrice);
                        break;
                    }
                }
                if (!itemFound) {
                    System.out.println("Item not found.");
                }
                else{
                    Cart_display();
                    System.out.println();
                    int totalAmount = 0;
                    for (Cart c : cart){
                        totalAmount +=c.getTotalPrice();
                    }
                    System.out.println("Total amount to pay : "+totalAmount+" Rs");
                    System.out.println("Confirm Cart ? 'Y'- Yes | 'N' - No");
                    String input_ = s.nextLine();
                    if (input_.equalsIgnoreCase("Y")){
                        break;
                    }
                    else{
                        edit_cart();
                    }
                }
                break;
            case 2:
                System.out.print("Enter the name of the item which you want to remove : ");
                String name = s.nextLine();
                Cart toDelete = null;
                for (Cart c : cart){
                    if (c.getItemName().equalsIgnoreCase(name)){
                        toDelete = c;
                    }
                }
                if (toDelete!=null){
                    cart.remove(toDelete);
                }
                else{
                    System.out.println("Item not found...");
                }
                Cart_display();
                System.out.println();
                int totalAmount = 0;
                for (Cart c : cart){
                    totalAmount +=c.getTotalPrice();
                }
                System.out.println("Total amount to pay : "+totalAmount+" Rs");
                System.out.println("Confirm Cart ? 'Y'- Yes | 'N' - No");
                String _input = s.nextLine();
                if (_input.equalsIgnoreCase("Y")){
                    break;
                }
                else{
                    edit_cart();
                }
                break;
            case 3:
                addToCart();
        }

    }
    void display() {
        System.out.println("Display Format : ID -> Name of Item -> Price -> Category -> Availability Status");
        System.out.println();
        for (items it : User.menu) {
            System.out.println(it.id + "     " +
                    it.item + "     " +
                    it.price + "     " +
                    it.category + "     " +
                    it.availability);
        }
        System.out.println();
    }
    void Cart_display(){
        System.out.println("Display Format : Name of Item -> quantity -> price -> Special Requests -> Address ->Total Price -> Customer Type -> Order Status");
        System.out.println();
        for (Cart c : currentCart){
            System.out.println(c.itemName+"     "+c.quantity+"     "+c.price+"     "+c.requests+"     "+c.deliveryAddress+"     "+c.totalPrice+" Rs"+"     "+c.customerType+"     "+c.orderStatus);
        }
    }
    void task(){
        System.out.println("Press '1' to search item by name");
        System.out.println("Press '2' to filter by category");
        System.out.println("Press '3' to sort by price");
        System.out.println("Press '4' to go back");
        System.out.print("Your input : ");
        int in = s.nextInt();
        s.nextLine();

        switch (in){
            case 1:
                System.out.print("Enter item : ");
                String item = s.nextLine();
                boolean itemFound = false;
                for (items it : User.menu){
                    if(it.getItem().equalsIgnoreCase(item)){
                        System.out.println("Item ID : "+it.getId()+"     "+
                                "Item Name : "+it.getItem()+"     "+
                                "Price: "+it.getPrice()+"     "+
                                "Category : "+it.getCategory()+"     "+
                                "Availability Status : "+it.getAvailability());
                        itemFound = true;
                    }
                }
                if (!itemFound) {
                    System.out.println("Item not found");
                }
                System.out.println();
                task();
                break;
            case 2:
                System.out.println("Enter Category : ");
                String category = s.nextLine();
                boolean item_Found = false;
                for (items it : User.menu){
                    if(it.getCategory().equalsIgnoreCase(category)){
                        System.out.println("Item ID : "+it.getId()+"     "+
                                "Item Name : "+it.getItem()+"     "+
                                "Price: "+it.getPrice()+"     "+
                                "Category : "+it.getCategory()+"     "+
                                "Availability Status : "+it.getAvailability());
                        item_Found = true;
                    }
                }
                if (!item_Found) {
                    System.out.println("Item not found");
                }
                System.out.println();
                task();
                break;
            case 3:
                User.menu.sort(new Comparator<items>() {
                    @Override
                    public int compare(items first, items second) {
                        return Integer.compare(first.getPrice(), second.getPrice());
                    }
                });
                System.out.println("Items sorted by price in ascending order:");
                display();
            case 4:
                function();
        }
    }
}
class Cart{
    String itemName;
    int quantity;
    int price;
    int totalPrice;
    String requests;
    String deliveryAddress;
    String customerType;
    String orderStatus;

    public Cart(String itemName, int quantity, int price, String requests, String deliveryAddress, int totalPrice, String customerType, String orderStatus){
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.totalPrice = totalPrice;
        this.requests = requests;
        this.deliveryAddress = deliveryAddress;
        this.customerType = customerType;
        this.orderStatus = orderStatus;
    }

    public String getItemName(){
        return itemName;
    }
    public int getQuantity(){
        return quantity;
    }
    public int getPrice(){
        return price;
    }
    public int getTotalPrice(){
        return totalPrice;
    }
    public String getRequests(){
        return requests;
    }
    public String getDeliveryAddress(){
        return deliveryAddress;
    }
    public String getCustomerType(){
        return customerType;
    }
    public String getOrderStatus(){
        return orderStatus;
    }
    public void setItemName(String newItem){
        itemName = newItem;
    }
    public void setQuantity(int newQuantity){
        quantity = newQuantity;
    }
    public void setPrice(int newPrice){
        price = newPrice;
    }
    public void setTotalPrice(int newPrice){
        totalPrice = newPrice;
    }
    public void setRequests(String newRequest){
        requests = newRequest;
    }
    public void setDeliveryAddress(String newAddress){
        deliveryAddress = newAddress;
    }
    public void setCustomerType(String newType){
        customerType = newType;
    }
    public void setOrderStatus(String newStatus){
        orderStatus = newStatus;
    }
}
