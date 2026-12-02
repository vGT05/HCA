package Classes.Repos;
import java.sql.*;

public class Conexao {
    private static final String url = "jdbc:sqlite:hca.sqlite";

    public static Connection conextar() throws SQLException{
        Connection conexao = DriverManager.getConnection(url);
        PreparedStatement sql = conexao.prepareStatement("pragma foreign_keys = on");
        sql.execute();
        sql.close();
        return conexao;
    }

}
