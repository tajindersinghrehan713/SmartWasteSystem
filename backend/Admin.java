package backend;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Admin {

    static Scanner sc =
            new Scanner(System.in);

    static void verifyWaste() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM waste_entries";

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs =
                    pst.executeQuery();

            System.out.println(
                    "\n===== ALL ENTRIES ====="
            );

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id")
                        + " | "
                        + rs.getString("username")
                        + " | "
                        + rs.getString("waste_type")
                        + " | "
                        + rs.getInt("quantity")
                        + " | Verified: "
                        + rs.getBoolean("verified")
                );
            }

            System.out.print(
                    "\nEnter Entry ID to Verify: "
            );

            int id =
                    sc.nextInt();

            sc.nextLine();

            String update =
                    "UPDATE waste_entries SET verified=true WHERE id=?";

            PreparedStatement pst2 =
                    con.prepareStatement(update);

            pst2.setInt(1, id);

            pst2.executeUpdate();

            System.out.println(
                    "Entry Verified Successfully!"
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}