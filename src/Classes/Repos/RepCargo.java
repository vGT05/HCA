package Classes.Repos;
import java.sql.*;
import Classes.Modelos.Cargo;
import java.util.List;
import java.util.ArrayList;

public class RepCargo {
    private Connection conexao;

    public RepCargo() throws SQLException{
        conexao = Conexao.conextar();
        criarTabela();
    }

    public void criarTabela() throws SQLException{
        String query = "" +
                "create table if not exists Cargos(" +
                "Id integer primary key autoincrement," +
                "Nome text not null unique," +
                "Salario real not null)";
        Statement sql = conexao.createStatement();
        sql.execute(query);
    }

    public void fecharConexao() throws SQLException{
      if (conexao != null && !conexao.isClosed());
      conexao.close();
    }

    public void cadastrarCargo(Cargo cargo) throws SQLException{
        String query = "insert into Cargos (Nome, Salario) values (?, ?)";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, cargo.getNome());
        sql.setDouble(2, cargo.getSalario());
        sql.executeUpdate();
        sql.close();
    }

    public List<Cargo> listaCargos() throws SQLException{
        List<Cargo> lista = new ArrayList<>();
        String query = "select * from Cargos";
        PreparedStatement sql = conexao.prepareStatement(query);
        ResultSet resultado = sql.executeQuery();

        while (resultado.next()){
            Cargo cargo = new Cargo(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getDouble("Salario")
            );
            lista.add(cargo);
        }
        sql.close();
        return lista;
    }

    public Cargo consultarCargoID(int id) throws SQLException{
        String query = "select * from Cargos where Id like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1,id);
        ResultSet resultado = sql.executeQuery();

        Cargo cargo = null;
        if (resultado.next()){
            cargo = new Cargo(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getDouble("Salario")
            );
        }
        sql.close();
        return cargo;
    }

    public boolean atualizarCargo(Cargo cargo) throws SQLException{
        String query = "update Cargos set Nome = ?, Salario = ? where Id like ?";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, cargo.getNome());
        sql.setDouble(2,cargo.getSalario());
        sql.setInt(3,cargo.getId());
        int linhas = sql.executeUpdate();
        sql.close();
        return linhas  > 0;
    }

    public boolean excluirCargo(int id) throws SQLException {

        String query = "DELETE FROM Cargos WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setInt(1, id);

        int linhas = sql.executeUpdate();

        sql.close();

        return linhas > 0;
    }
}
