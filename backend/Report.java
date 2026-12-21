package backend;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Report {

    public static void generateReport(String currentUser) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM waste_entries WHERE username=?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, currentUser);

            ResultSet rs =
                    pst.executeQuery();

            int wet = 0;
            int dry = 0;
            int plastic = 0;

            System.out.println(
                    "\n===== WASTE REPORT ====="
            );

            while(rs.next()) {

                String type =
                        rs.getString("waste_type");

                int qty =
                        rs.getInt("quantity");

                boolean verified =
                        rs.getBoolean("verified");

                System.out.println(
                        "Type: " + type +
                        " | Quantity: " + qty +
                        " | Verified: " + verified
                );

                if(type.equalsIgnoreCase("wet")) {

                    wet += qty;

                } else if(type.equalsIgnoreCase("dry")) {

                    dry += qty;

                } else {

                    plastic += qty;
                }
            }

            int total =
                    wet + dry + plastic;

            System.out.println(
                    "\nWet Waste: " + wet
            );

            System.out.println(
                    "Dry Waste: " + dry
            );

            System.out.println(
                    "Plastic Waste: " + plastic
            );

            System.out.println(
                    "Total Waste: " + total
            );

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}