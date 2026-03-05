import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "Jay9Nine!";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL successfully!");

            Statement st = con.createStatement();

            String createStudentTable =
                    "CREATE TABLE IF NOT EXISTS Student (" +
                            "id INT PRIMARY KEY AUTO_INCREMENT, " +
                            "name VARCHAR(50), " +
                            "age INT)";

            st.executeUpdate(createStudentTable);

            System.out.println("Student table created!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
