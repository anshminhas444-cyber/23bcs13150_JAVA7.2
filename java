import java.sql.*;
import java.util.*;

public class ProductCRUD {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "password");
        con.setAutoCommit(false); // Transaction Handling
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Product Menu ---");
            System.out.println("1. Insert Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: // Insert
                    PreparedStatement ps1 = con.prepareStatement("INSERT INTO Product VALUES (?, ?, ?, ?)");
                    System.out.print("ProductID: "); int id = sc.nextInt();
                    System.out.print("ProductName: "); String name = sc.next();
                    System.out.print("Price: "); double price = sc.nextDouble();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    ps1.setInt(1, id); ps1.setString(2, name); ps1.setDouble(3, price); ps1.setInt(4, qty);
                    ps1.executeUpdate();
                    con.commit();
                    System.out.println("Product Inserted Successfully!");
                    break;

                case 2: // Display
                    ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Product");
                    System.out.println("ProductID\tName\tPrice\tQuantity");
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getDouble(3) + "\t" + rs.getInt(4));
                    }
                    break;

                case 3: // Update
                    PreparedStatement ps2 = con.prepareStatement("UPDATE Product SET Price=? WHERE ProductID=?");
                    System.out.print("Enter ProductID to Update: "); int uid = sc.nextInt();
                    System.out.print("Enter New Price: "); double newPrice = sc.nextDouble();
                    ps2.setDouble(1, newPrice); ps2.setInt(2, uid);
                    ps2.executeUpdate();
                    con.commit();
                    System.out.println("Record Updated!");
                    break;

                case 4: // Delete
                    PreparedStatement ps3 = con.prepareStatement("DELETE FROM Product WHERE ProductID=?");
                    System.out.print("Enter ProductID to Delete: "); int did = sc.nextInt();
                    ps3.setInt(1, did);
                    ps3.executeUpdate();
                    con.commit();
                    System.out.println("Record Deleted!");
                    break;

                case 5:
                    con.close();
                    System.exit(0);
            }
        }
    }
