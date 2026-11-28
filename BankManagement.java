import java.sql.*;
import java.util.*;

public class BankManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "mysql@123Karanam";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected !!!!!!");

            String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, 112);
            ps.setString(2, "Sruthi");
            ps.setString(3, "Current");
            ps.setDouble(4, 450000);
            ps.executeUpdate();
            System.out.println("Bank account created successfully.");

            String selectQuery = "SELECT * FROM bank_accounts";
            PreparedStatement ps2 = con.prepareStatement(selectQuery);
            ResultSet rs = ps2.executeQuery();

            System.out.println("All Bank Accounts:");
            while (rs.next()) {
                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Account Type: " + rs.getString("account_type"));
                System.out.println("Balance: " + rs.getDouble("balance"));
                System.out.println();
            }

            System.out.print("Enter account ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM bank_accounts WHERE account_id = ?";
            PreparedStatement ps3 = con.prepareStatement(searchQuery);
            ps3.setInt(1, searchId);
            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println("Account ID: " + rs2.getInt("account_id"));
                System.out.println("Customer Name: " + rs2.getString("customer_name"));
                System.out.println("Account Type: " + rs2.getString("account_type"));
                System.out.println("Balance: " + rs2.getDouble("balance"));
            } else {
                System.out.println("Account ID not found.");
            }

            System.out.print("Enter account ID for transaction: ");
            int transactionId = sc.nextInt();

            String balanceQuery = "SELECT balance FROM bank_accounts WHERE account_id = ?";
            PreparedStatement ps4 = con.prepareStatement(balanceQuery);
            ps4.setInt(1, transactionId);
            ResultSet rs3 = ps4.executeQuery();

            if (rs3.next()) {
                double currentBalance = rs3.getDouble("balance");

                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.print("Choose transaction: ");
                int choice = sc.nextInt();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                if (amount <= 0) {
                    System.out.println("Amount must be greater than zero.");
                } else if (choice == 1) {
                    String depositQuery = "UPDATE bank_accounts SET balance = balance + ? WHERE account_id = ?";
                    PreparedStatement ps5 = con.prepareStatement(depositQuery);
                    ps5.setDouble(1, amount);
                    ps5.setInt(2, transactionId);
                    ps5.executeUpdate();
                    System.out.println("Deposit successful.");
                    ps5.close();
                } else if (choice == 2) {
                    if (amount > currentBalance) {
                        System.out.println("Insufficient balance. Withdrawal denied.");
                    } else {
                        String withdrawQuery = "UPDATE bank_accounts SET balance = balance - ? WHERE account_id = ?";
                        PreparedStatement ps6 = con.prepareStatement(withdrawQuery);
                        ps6.setDouble(1, amount);
                        ps6.setInt(2, transactionId);
                        ps6.executeUpdate();
                        System.out.println("Withdrawal successful.");
                        ps6.close();
                    }
                } else {
                    System.out.println("Invalid transaction choice.");
                }

                String updatedQuery = "SELECT balance FROM bank_accounts WHERE account_id = ?";
                PreparedStatement ps7 = con.prepareStatement(updatedQuery);
                ps7.setInt(1, transactionId);
                ResultSet rs4 = ps7.executeQuery();

                if (rs4.next()) {
                    System.out.println("Updated Balance: " + rs4.getDouble("balance"));
                }

                rs4.close();
                ps7.close();
            } else {
                System.out.println("Account ID not found.");
            }

            rs.close();
            rs2.close();
            rs3.close();
            ps.close();
            ps2.close();
            ps3.close();
            ps4.close();
            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
