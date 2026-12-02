package Classes.Repos;
import Classes.Modelos.Funcionario;
import java.sql.*;
import java.util.*;

public class RepFunc {
    private Connection conexao;

    public RepFunc() throws SQLException{
        conexao = Conexao.conextar();
        criarTabela();
    }

    public void criarTabela() throws SQLException{
        String query = "create table if not exists Funcionarios(" +
                "Id integer primary key autoincrement," +
                "Nome text not null, " +
                "Cpf text not null unique, " +
                "Fone text not null, " +
                "CargoId integer not null, " +
                "Ativo integer not null default 1, " +
                "foreign key (CargoId) references Cargos(Id)" +
                ")";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.executeUpdate();
        sql.close();
    }
    public void fecharConexao()throws SQLException{
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }

    public void cadastrarFuncionario(Funcionario funcionario)throws SQLException{
        String query = "insert into Funcionarios (Nome, Cpf, Fone, CargoId) values (?, ?, ?, ?)";
        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setString(1, funcionario.getNome());
        sql.setString(2,funcionario.getCpf());
        sql.setString(3,funcionario.getFone());
        sql.setInt(4,funcionario.getCargoId());

        sql.executeUpdate();
        sql.close();
    }

    public List<Funcionario> listaFuncionarios() throws SQLException{
        List<Funcionario> lista = new ArrayList<>();
        String querty = "select * from Funcionarios";
        PreparedStatement sql = conexao.prepareStatement(querty);
        ResultSet resultado = sql.executeQuery();

        while (resultado.next()){
            Funcionario funcionario = new Funcionario(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getString("Cpf"),
                    resultado.getString("Fone"),
                    resultado.getInt("CargoId"),
                    resultado.getBoolean("Ativo")
            );
            lista.add(funcionario);
        }
        resultado.close();
        sql.close();

        return lista;
    }
    public Funcionario consultarFuncionarioID(int id) throws SQLException {

        String query = "SELECT * FROM Funcionarios WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, id);

        ResultSet resultado = sql.executeQuery();

        Funcionario funcionario = null;

        if (resultado.next()) {
            funcionario = new Funcionario(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getString("Cpf"),
                    resultado.getString("Fone"),
                    resultado.getInt("CargoId"),
                    resultado.getBoolean("Ativo")
            );
        }

        resultado.close();
        sql.close();

        return funcionario;
    }


    public boolean atualizarFuncionario(Funcionario funcionario) throws SQLException {

        String query = "UPDATE Funcionarios SET Nome = ?, Cpf = ?, Fone = ?, CargoId = ? WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setString(1, funcionario.getNome());
        sql.setString(2, funcionario.getCpf());
        sql.setString(3, funcionario.getFone());
        sql.setInt(4, funcionario.getCargoId());
        sql.setInt(5, funcionario.getId());

        int linhas = sql.executeUpdate();

        sql.close();

        return linhas > 0;
    }


    public boolean alterarStatus(int id, boolean ativo) throws SQLException {

        String query = "UPDATE Funcionarios SET Ativo = ? WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setBoolean(1, ativo);
        sql.setInt(2, id);

        int linhas = sql.executeUpdate();

        sql.close();

        return linhas > 0;
    }


    public boolean excluirFuncionario(int id) throws SQLException {

        String query = "DELETE FROM Funcionarios WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setInt(1, id);

        int linhas = sql.executeUpdate();

        sql.close();

        return linhas > 0;
    }

}
