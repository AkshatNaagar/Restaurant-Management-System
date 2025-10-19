// Complete Restaurant Management System FUll CRUD operations

/*import java.sql.*;
import java.util.*;

public class Main {

    static final String DB_URL = "jdbc:mysql://localhost:3306/restaurant_db";
    static final String USER = "root";
    static final String PASS = "Akshneet@0207";

    static Scanner sc = new Scanner(System.in);
    static String currentUsername = null;
    static boolean isAdmin = false;

    static OrderStack orderHistory = new OrderStack();
    static OrderQueue orderQueue = new OrderQueue();

    public static void main(String[] args) {
        System.out.println("=== Welcome to Our Restaurant ===");

        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("\n1. Login\n2. Sign Up\n3. Exit");
            System.out.print("Choose an option: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    loggedIn = login();
                    break;
                case 2:
                    signup();
                    break;
                case 3:
                    System.out.println("Good Bye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        if (isAdmin) {
            int choice;
            do {
                System.out.println("\n=== Admin Panel ===");
                System.out.println("1. View Menu");
                System.out.println("2. Add Menu Item");
                System.out.println("3. Update Menu Item");
                System.out.println("4. Delete Menu Item");
                System.out.println("5. View All Users");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        viewMenu();
                        break;
                    case 2:
                        addMenuItem();
                        break;
                    case 3:
                        updateMenuItem();
                        break;
                    case 4:
                        deleteMenuItem();
                        break;
                    case 5:
                        viewAllUsers();
                        break;
                    case 6:
                        System.out.println("Exiting Admin Panel. Bye!");
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            } while (choice != 6);
        } else {
            int choice;
            do {
                System.out.println("\n=== Restaurant Management System ===");
                System.out.println("1. View Menu");
                System.out.println("2. Search Menu Item");
                System.out.println("3. Place an Order");
                System.out.println("4. View Order Queue");
                System.out.println("5. Show Previous Order History");
                System.out.println("6. Exit");
                System.out.println("7. Update Password");
                System.out.println("8. Delete an Order by Order ID");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        viewMenu();
                        break;
                    case 2:
                        searchMenuItem();
                        break;
                    case 3:
                        placeOrder();
                        break;
                    case 4:
                        orderQueue.display();
                        break;
                    case 5:
                        showPreviousOrderHistory();
                        break;
                    case 6:
                        System.out.println("Exiting System. Bye!");
                        break;
                    case 7:
                        updatePassword();
                        break;
                    case 8:
                        deleteOrderById();
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            } while (choice != 6);
        }
    }
    static boolean login() {
        System.out.println("Enter username: ");
        currentUsername = sc.nextLine();
        System.out.println("Enter Password: ");
        String password = sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "SELECT * FROM Users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, currentUsername);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                isAdmin = rs.getBoolean("is_admin");
                System.out.println("Login successful. Welcome, " + currentUsername + "!");
                return true;
            } else {
                System.out.println("Invalid username or password.");
                currentUsername = null;
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Database error during login: " + e.getMessage());
            return false;
        }
    }

    static void signup() {
        System.out.println("choose a username: ");
        String username = sc.nextLine();
        System.out.print("Choose a password: ");
        String password = sc.nextLine();

        try (Connection conn = connectDB()) {
            String checkSql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement checkStat = conn.prepareStatement(checkSql);
            checkStat.setString(1, username);
            ResultSet rs = checkStat.executeQuery();

            if (rs.next()) {
                System.out.println("Username already exists. Try a different one.");
                return;
            }

            String insertSql = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.executeUpdate();

            System.out.println("Sign-up successful! You can now log in.");
        } catch (SQLException e) {
            System.out.println("Database error during sign-up: " + e.getMessage());
        }
    }
    static void addMenuItem() {
        System.out.print("Enter item name: ");
        String name = sc.nextLine();
        System.out.print("Enter item price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "INSERT INTO menu (name, price) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.executeUpdate();
            System.out.println("Item added to menu.");
        } catch (SQLException e) {
            System.out.println("Error adding menu item: " + e.getMessage());
        }
    }

    static void updateMenuItem() {
        System.out.print("Enter item ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new name: ");
        String newName = sc.nextLine();
        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();
        sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "UPDATE menu SET name = ?, price = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newName);
            pstmt.setDouble(2, newPrice);
            pstmt.setInt(3, id);
            int updated = pstmt.executeUpdate();
            if (updated > 0) System.out.println("Menu item updated.");
            else System.out.println("Item not found.");
        } catch (SQLException e) {
            System.out.println("Error updating menu item: " + e.getMessage());
        }
    }

    static void deleteMenuItem() {
        System.out.print("Enter item ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "DELETE FROM menu WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) System.out.println("Item deleted.");
            else System.out.println("Item not found.");
        } catch (SQLException e) {
            System.out.println("Error deleting menu item: " + e.getMessage());
        }
    }

    static void viewAllUsers() {
        try (Connection conn = connectDB()) {
            String sql = "SELECT username, role FROM users";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            System.out.println("\n--- Registered Users ---");
            while (rs.next()) {
                System.out.println(rs.getString("username") + " | Role: " + rs.getString("role"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    }

    static void updatePassword() {
        System.out.print("Enter your current password: ");
        String currentPassword = sc.nextLine();
        System.out.print("Enter new password: ");
        String newPassword = sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "UPDATE users SET password = ? WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newPassword);
            pstmt.setString(2, currentUsername);
            pstmt.setString(3, currentPassword);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Password updated successfully!");
            } else {
                System.out.println("Incorrect current password.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating password:" + e.getMessage());
        }
    }

    static void deleteOrderById() {
        System.out.println("Enter Order ID to delete: ");
        String orderId = sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "DELETE FROM orders WHERE order_id = ? AND username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, orderId);
            pstmt.setString(2, currentUsername);

            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Order deleted successfully.");
            } else {
                System.out.println("No such order found or you do not have permission to delete it.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting order:" + e.getMessage());
        }
    }

    static void viewMenu() {
        try (Connection conn = connectDB()) {
            String sql = "Select * FROM menu";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- Menu ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("name") + " - ₹" + rs.getInt("price"));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void searchMenuItem() {
        System.out.print("Enter item to be searched: ");
        String searchItem = sc.nextLine();

        try (Connection conn = connectDB()) {
            String sql = "SELECT * FROM menu WHERE name LIKE ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + searchItem + "%");
            ResultSet rs = pstmt.executeQuery();

            boolean found = false;
            while (rs.next()) {
                System.out.println("Found:" + rs.getString("name") + " - ₹" + rs.getDouble("price"));
                found = true;
            }

            if (!found) {
                System.out.println("Item not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database error:" + e.getMessage());
        }
    }

    static String generateOrderId() {
        return "ORD" + System.currentTimeMillis();
    }

    static void placeOrder() {
        List<Integer> itemIds = new ArrayList<>();
        String more;
        do {
            viewMenu();
            System.out.print("Select item ID to add to order: ");
            int itemId = sc.nextInt();
            sc.nextLine();
            itemIds.add(itemId);
            orderQueue.enqueue(itemId);

            System.out.print("Add more items? (yes/no): ");
            more = sc.nextLine().toLowerCase();
        } while (more.equals("yes"));

        try (Connection conn = connectDB()) {
            double totalPrice = 0;
            StringBuilder orderDetails = new StringBuilder();

            for (int id : itemIds) {
                String sql = "SELECT * FROM menu WHERE id=?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    String itemName = rs.getString("name");
                    double price = rs.getDouble("price");
                    orderDetails.append(itemName).append(" (₹").append(price).append("), ");
                    totalPrice += price;
                }
            }

            if (orderDetails.length() > 0) {
                orderDetails.setLength(orderDetails.length() - 2);
            }

            String orderId = generateOrderId();

            String insertSql = "INSERT INTO orders (username, order_details, total_price, order_id) VALUES (?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setString(1, currentUsername);
            insertStmt.setString(2, orderDetails.toString());
            insertStmt.setDouble(3, totalPrice);
            insertStmt.setString(4, orderId);
            insertStmt.executeUpdate();

            orderHistory.push(currentUsername, orderDetails.toString());
            System.out.println("Order placed successfully!");
            System.out.println("Order ID: " + orderId + " | Total: ₹" + totalPrice);
        } catch (SQLException e) {
            System.out.println("Error while placing order: " + e.getMessage());
        }
    }

    static void showPreviousOrderHistory() {
        try (Connection conn = connectDB()) {
            String sql = "SELECT * FROM orders WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, currentUsername);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- Order History for " + currentUsername + " ---");
            boolean found = false;
            while (rs.next()) {
                System.out.println("Order: " + rs.getString("order_details") + " | Total: ₹" + rs.getDouble("total_price"));
                found = true;
            }
            if (!found) {
                System.out.println("No order history found.");
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving order history: " + e.getMessage());
        }
    }

    static Connection connectDB() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    static class OrderQueue {
        private static class Node {
            int itemId;
            Node next;

            Node(int itemId) {
                this.itemId = itemId;
                this.next = null;
            }
        }

        private Node front, rear;

        public void enqueue(int itemId) {
            Node newNode = new Node(itemId);
            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        public void display() {
            Node current = front;
            System.out.println("\n--- Order Queue ---");
            while (current != null) {
                System.out.print(current.itemId + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    static class 2OrderStack {
        private static class Node {
            String username;
            String orderDetails;
            Node next;

            Node(String username, String orderDetails) {
                this.username = username;
                this.orderDetails = orderDetails;
            }
        }

        private Node top;

        public void push(String username, String orderDetails) {
            Node newNode = new Node(username, orderDetails);
            newNode.next = top;
            top = newNode;
        }
    }
}*/
