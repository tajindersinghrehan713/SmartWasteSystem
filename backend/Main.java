package backend;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    static Scanner sc =
            new Scanner(System.in);

    static String currentUser = "";

    // ================= REGISTER =================

    static void registerUser() {

        try {

            Connection con =
                    DBConnection.getConnection();

            System.out.print(
                    "Enter Username: "
            );

            String username =
                    sc.nextLine();

            System.out.print(
                    "Enter Password: "
            );

            String password =
                    sc.nextLine();

            if(username.isEmpty()
                    || password.isEmpty()) {

                System.out.println(
                        "Fields cannot be empty!"
                );

                return;
            }

            String checkQuery =
                    "SELECT * FROM users WHERE username=?";

            PreparedStatement checkStmt =
                    con.prepareStatement(checkQuery);

            checkStmt.setString(
                    1,
                    username
            );

            ResultSet rs =
                    checkStmt.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Username already exists!"
                );

                return;
            }

            String insertQuery =
                    "INSERT INTO users(username,password,points) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(insertQuery);

            pst.setString(1, username);

            pst.setString(2, password);

            pst.setInt(3, 0);

            pst.executeUpdate();

            System.out.println(
                    "Registration Successful!"
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= LOGIN =================

    static void loginUser() {

        try {

            Connection con =
                    DBConnection.getConnection();

            System.out.print(
                    "Enter Username: "
            );

            String username =
                    sc.nextLine();

            System.out.print(
                    "Enter Password: "
            );

            String password =
                    sc.nextLine();

            String query =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, username);

            pst.setString(2, password);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                currentUser = username;

                System.out.println(
                        "\nLogin Successful!"
                );

                System.out.println(
                        "Welcome " + currentUser
                );

                userMenu();

            } else {

                System.out.println(
                        "Invalid Username or Password!"
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= ADD WASTE =================

    static void addWaste() {

        try {

            Connection con =
                    DBConnection.getConnection();

            System.out.print(
                    "Enter Waste Type (wet/dry/plastic): "
            );

            String type =
                    sc.nextLine();

            System.out.print(
                    "Enter Quantity: "
            );

            int quantity =
                    sc.nextInt();

            sc.nextLine();

            int reward =
                    RewardSystem.calculateReward(
                            type,
                            quantity
                    );

            String query =
                    "INSERT INTO waste_entries(username,waste_type,quantity,reward_points,verified) VALUES(?,?,?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, currentUser);

            pst.setString(2, type);

            pst.setInt(3, quantity);

            pst.setInt(4, reward);

            pst.setBoolean(5, false);

            pst.executeUpdate();

            String updatePoints =
                    "UPDATE users SET points = points + ? WHERE username=?";

            PreparedStatement pst2 =
                    con.prepareStatement(updatePoints);

            pst2.setInt(1, reward);

            pst2.setString(2, currentUser);

            pst2.executeUpdate();

            System.out.println(
                    "Waste Added Successfully!"
            );

            System.out.println(
                    "Reward Points Earned: "
                    + reward
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= SEARCH WASTE =================

    static void searchWaste() {

        try {

            Connection con =
                    DBConnection.getConnection();

            System.out.print(
                    "Enter Waste Type: "
            );

            String search =
                    sc.nextLine();

            String query =
                    "SELECT * FROM waste_entries WHERE username=? AND waste_type=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, currentUser);

            pst.setString(2, search);

            ResultSet rs =
                    pst.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println(
                        rs.getString("waste_type")
                        + " | "
                        + rs.getInt("quantity")
                );
            }

            if(!found) {

                System.out.println(
                        "No Records Found!"
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= SORT WASTE =================

    static void sortWaste() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM waste_entries WHERE username=? ORDER BY quantity ASC";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, currentUser);

            ResultSet rs =
                    pst.executeQuery();

            System.out.println(
                    "\n===== SORTED RECORDS ====="
            );

            while(rs.next()) {

                System.out.println(
                        rs.getString("waste_type")
                        + " | "
                        + rs.getInt("quantity")
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= VIEW POINTS =================

    static void viewPoints() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT points FROM users WHERE username=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, currentUser);

            ResultSet rs =
                    pst.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Reward Points: "
                        + rs.getInt("points")
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // ================= USER MENU =================

    static void userMenu() {

        int choice;

        do {

            System.out.println(
                    "\n===== USER MENU ====="
            );

            System.out.println(
                    "1. Add Waste"
            );

            System.out.println(
                    "2. Generate Report"
            );

            System.out.println(
                    "3. Search Waste"
            );

            System.out.println(
                    "4. Sort Waste"
            );

            System.out.println(
                    "5. View Reward Points"
            );

            System.out.println(
                    "6. Verify Waste (Admin)"
            );

            System.out.println(
                    "7. Logout"
            );

            System.out.print(
                    "Enter Choice: "
            );

            choice =
                    sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    addWaste();

                    break;

                case 2:

                    Report.generateReport(
                            currentUser
                    );

                    break;

                case 3:

                    searchWaste();

                    break;

                case 4:

                    sortWaste();

                    break;

                case 5:

                    viewPoints();

                    break;

                case 6:

                    Admin.verifyWaste();

                    break;

                case 7:

                    System.out.println(
                            "Logged Out!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }

        } while(choice != 7);
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println(
                    "\n===== SMART WASTE SYSTEM ====="
            );

            System.out.println(
                    "1. Register"
            );

            System.out.println(
                    "2. Login"
            );

            System.out.println(
                    "3. Exit"
            );

            System.out.print(
                    "Enter Choice: "
            );

            choice =
                    sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:

                    registerUser();

                    break;

                case 2:

                    loginUser();

                    break;

                case 3:

                    System.out.println(
                            "Exiting..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }

        } while(choice != 3);
    }
}