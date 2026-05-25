import java.io.*;

public class Orders {
    String UserID;
    String ItemName;
    int quantity;
    int price;

    public Orders(String UserID, String ItemName, int quantity, int price){
        this.UserID = UserID;
        this.ItemName = ItemName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getUserID(){
        return UserID;
    }
    public String getItemName(){
        return ItemName;
    }
    public int getQuantity(){
        return quantity;
    }
    public int getPrice(){
        return price;
    }

    public static void transfer_to_file(Orders orders, String file_name){
        try {
            FileWriter writer = new FileWriter(file_name,true);
            String details = "User ID : "+ orders.getUserID() + " , Item : "+ orders.getItemName() + " , Quantity : "+ orders.getQuantity() + " , Price : "+ orders.getPrice()+ " Rs";
            writer.write(details);
            writer.write("\n\n");
            writer.close();
            System.out.println();
            System.out.println("Order Saved To File");

        }catch (IOException e){
            System.out.println("Can't save the order due to an undefined error: " + e.getMessage());
        }
    }
}
class Users {
    private static int id = 1;
    private String userID;
    private String password;
    private String type;

    public Users(String userID, String password, String type) {
        this.userID = userID;
        this.password = password;
        this.type = type;
    }

    String getType() {
        return type;
    }

    String getUserID() {
        return userID;
    }

    String getPassword() {
        return password;
    }

    public static void transferToFile(String file, Users users) {
        try {
            FileWriter writer = new FileWriter(file, true);
            String details = "ID : " + id + "( " + users.getType() + " )" + "\n      User ID : " + users.getUserID() + "\n      Password : " + users.getPassword();
            writer.write(details);
            writer.write("\n\n");
            writer.close();
            id++;
            System.out.println();
            System.out.println("User saved To File");
            System.out.println();
            System.out.println("User  Credentials:");
            readFromFile("Users.txt");
            System.out.println();
        } catch (IOException e) {
            System.out.println("Can't save the User due to an undefined error: " + e.getMessage());
        }
    }

    public static void readFromFile(String file) throws FileNotFoundException {
        //FileReader reader = new FileReader("Users.txt");
        try (BufferedReader read = new BufferedReader(new FileReader(file))) {
            String string = null;
            while ((string = read.readLine()) != null) {
                if (string.startsWith("ID :")) {
                    // Reading line for ID
                    String[] p = string.split(" ");
                    // Reading line for User ID
                    String user_id = read.readLine().split(" : ")[1].trim();
                    // Reading line for password
                    String pass = read.readLine().split(" : ")[1].trim();
                    // Reading line for user type
                    String user_type = p[3].replace("(", "").replace(")", "");

                    Users user = new Users(user_id, pass, user_type);

                    System.out.println("User ID: " + user.getUserID());
                    System.out.println("Password: " + user.getPassword());
                    System.out.println("Type: " + user.getType());
                    System.out.println();
                }
            }
        } catch (IOException e) {
            System.out.println("Can't read file: " + e.getMessage());
        }
    }
}