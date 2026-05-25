import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class User {
    public Scanner s = new Scanner(System.in);
    public static ArrayList<String> list = new ArrayList<>();
    public static ArrayList<items> menu = new ArrayList<>();
    public static void menu(){
        if (menu.isEmpty()) {
            items item1 = new items(1, "Maggie", 20, "snacks", "available");
            items item2 = new items(2, "Special Thali", 65, "Meal", "Out of stock");
            items item3 = new items(3, "Soda", 15, "beverages", "available");
            items item4 = new items(4, "Rajma Rice", 35, "Meal", "available");
            items item5 = new items(5, "Orange Juice", 25, "beverages", "Out of stock");
            items item6 = new items(6, "Samosa", 15, "snacks", "available");
            items item7 = new items(7, "Dosa", 30, "Meal", "available");
            items item8 = new items(8, "Milk", 20, "beverages", "available");
            items item9 = new items(9, "Veg Roll", 20, "snacks", "Out of stock");

            menu.add(item1);
            menu.add(item2);
            menu.add(item3);
            menu.add(item4);
            menu.add(item5);
            menu.add(item6);
            menu.add(item7);
            menu.add(item8);
            menu.add(item9);

            try {
                FileWriter writer = new FileWriter("menu.txt",false);
                String structure = "Display Format : ID -> Name of Item -> Price -> Category -> Availability Status\n";
                writer.write(structure);
                for (items it : User.menu) {
                    String item = "Item ID : " + it.id + "     " + "Item Name : " + it.item + "     " + "Price: " + it.price + "     " + "Category : " + it.category + "     " + "Availability Status : " + it.availability;
                    writer.write(item);
                    writer.write("\n");
                }
                writer.close();
            }
            catch (IOException e){
                System.out.println("Can't save the items due to an undefined error: " + e.getMessage());
            }
        }
    }
    public static void credentials(){
        // For Customer
        String c_email = "customer@iiitd.ac.in";
        String c_pass = "customer";
        // For Staff Member
        String s_email = "staff@iiitd.ac.in";
        String s_pass = "staff";

        list.add(c_email);
        list.add(c_pass);
        list.add(s_email);
        list.add(s_pass);
    }
    void role_(){
        menu();
        credentials();
        System.out.println("Register according to your role:");
        System.out.println("Press '1' For Member of Canteen Staff");
        System.out.println("Press '2' For Customer");
        System.out.println("Press '3' For Close Application");
        System.out.print("Enter Your Choice : ");
        int input = s.nextInt();
        s.nextLine();
        switch (input){
            case 1:
                register_staff();
                break;
            case 2:
                register_customer();
                break;
            case 3:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid Input.....try again");
                role_();
                break;
        }
    }

    void register_staff(){
        System.out.println("Registering as Canteen Staff Member -");
        System.out.print("Enter Your Email ID : ");
        String id = s.nextLine();
        System.out.print("Enter Your Password : ");
        String pass = s.nextLine();
        System.out.print("Confirm Password : ");
        String confirm = s.nextLine();
        //list.add(id);
        if (pass.equals(confirm)){
            //list.add(pass);
            String type = "Staff Member";
            Users users = new Users(id,pass,type);
            Users.transferToFile("Users.txt",users);

            System.out.println("You are registered successfully");
        }
        else{
            System.out.println("Your Password doesn't match.....try again.");
            register_staff();
        }
        login_staff();
    }

    void register_customer(){
        System.out.println("Registering as Customer -");
        System.out.print("Enter Your Email ID : ");
        String id = s.nextLine();
        System.out.print("Enter Your Password : ");
        String pass = s.nextLine();
        System.out.print("Confirm Password : ");
        String confirm = s.nextLine();
        //list.add(id);
        if (pass.equals(confirm)){
            //list.add(pass);
            String type = "Customer";
            Users users = new Users(id,pass,type);
            Users.transferToFile("Users.txt",users);

            System.out.println("You are registered successfully");
        }
        else{
            System.out.println("Your Password doesn't match.....try again.");
            register_staff();
        }

        login_customer();
    }
    void login_staff(){
        System.out.println("Logging in -");
        System.out.println("press '1' for login");
        System.out.println("press '2' for logout");

        System.out.print("Enter Your Choice : ");
        int input = s.nextInt();
        s.nextLine();
        switch (input){
            case 1:
                Admin admin = new Admin();
                admin.log_in();
                break;
            case 2:
                //list.clear();
                role_();
                break;
            default:
                System.out.println("Invalid Input, Enter again.");
                login_staff();
                break;
        }
    }

    void login_customer(){
        System.out.println("Logging in -");
        System.out.println("press '1' for login");
        System.out.println("press '2' for logout");

        System.out.print("Enter Your Choice : ");
        int input = s.nextInt();
        switch (input){
            case 1:
                Customer customer = new Customer();
                customer.log_in();
                break;
            case 2:
                //list.clear();
                role_();
                break;
            default:
                System.out.println("Invalid Input, Enter again.");
                login_customer();
        }
    }
}
