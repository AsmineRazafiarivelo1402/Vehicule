import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public Connection getConnection (){
        Dotenv dotenv = Dotenv.load();
        try{
            final String jdbcUrl = dotenv.get("JDBC_URL");
            final String jdbcUser = dotenv.get("JDBC_USER");
            final String jdbcPassWord = dotenv.get("JDBC_PASSWORD");
            return DriverManager.getConnection(jdbcUrl,jdbcUser,jdbcPassWord);
        } catch (SQLException e) {
            throw new RuntimeException("Connection failed");
        }
    }

}
