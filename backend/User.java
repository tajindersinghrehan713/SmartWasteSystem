package backend;
public class User {

    String username;
    String password;
    int points;

    User(String username,
         String password,
         int points) {

        this.username = username;
        this.password = password;
        this.points = points;
    }
}