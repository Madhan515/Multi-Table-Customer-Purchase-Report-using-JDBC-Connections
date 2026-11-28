package JDBCconnections;

import java.sql.*;

public class CustomerPurchaseReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String user = "root";
        String password = "MT0322152007";

        try {

            Connection con =
                DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

          
            System.out.println("\n===== CUSTOMER PURCHASE DETAILS =====");

            String query1 =
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, p.price, " +
                "(p.price * o.quantity) AS total_amount " +
                "FROM customers c " +
                "INNER JOIN orders o ON c.customer_id = o.customer_id " +
                "INNER JOIN products p ON o.product_id = p.product_id " +
                "ORDER BY c.customer_id, o.order_id";

            PreparedStatement ps1 =
                con.prepareStatement(query1);

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {

                System.out.println(
                    "Customer: " + rs1.getString("customer_name") +
                    " | Product: " + rs1.getString("product_name") +
                    " | Quantity: " + rs1.getInt("quantity") +
                    " | Price: " + rs1.getBigDecimal("price") +
                    " | Total Amount: " +
                    rs1.getBigDecimal("total_amount")
                );
            }

            rs1.close();
            ps1.close();

            
            System.out.println("\n===== ALL CUSTOMER DETAILS =====");

            String query2 =
                "SELECT c.customer_id, c.customer_name, " +
                "p.product_name, o.quantity " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "LEFT JOIN products p ON o.product_id = p.product_id " +
                "ORDER BY c.customer_id, o.order_id";

            PreparedStatement ps2 =
                con.prepareStatement(query2);

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {

                String product = rs2.getString("product_name");

                if (product == null) {
                    product = "No Orders";
                }

                System.out.println(
                    "Customer ID: " + rs2.getInt("customer_id") +
                    " | Name: " + rs2.getString("customer_name") +
                    " | Product: " + product +
                    " | Quantity: " + rs2.getObject("quantity")
                );
            }

            rs2.close();
            ps2.close();

         
            System.out.println("\n===== TOTAL ORDERS FOR EACH CUSTOMER =====");

            String query3 =
                "SELECT c.customer_id, c.customer_name, " +
                "COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name " +
                "ORDER BY c.customer_id";

            PreparedStatement ps3 =
                con.prepareStatement(query3);

            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next()) {

                System.out.println(
                    "Customer ID: " + rs3.getInt("customer_id") +
                    " | Name: " + rs3.getString("customer_name") +
                    " | Total Orders: " + rs3.getInt("total_orders")
                );
            }

            rs3.close();
            ps3.close();

          
            con.close();

            System.out.println("\nReport Generated Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }
}