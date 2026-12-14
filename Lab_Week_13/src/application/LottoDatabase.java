package application;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class LottoDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/lotto_db";
    private static final String USER = "root";
    private static final String PASSWORD = "class123";

    public static void save(int run, ArrayList<Integer> numbers) {
        try {
            Connection c = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "INSERT INTO lotto (run_number, numbers) VALUES (?, ?)";
            PreparedStatement p = c.prepareStatement(sql);
            p.setInt(1, run);
            p.setString(2, numbers.toString());
            p.executeUpdate();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
