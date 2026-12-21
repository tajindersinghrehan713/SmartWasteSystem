package backend;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static final String URL =
            "jdbc:mysql://localhost:3306/smartwaste";

    static final String USER =
            "root";

    static final String PASSWORD =
            "1234";

    public static Connection getConnection() {

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            Connection con =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            return con;

        } catch(Exception e) {

            System.out.println(e);
        }

        return null;
    }
}