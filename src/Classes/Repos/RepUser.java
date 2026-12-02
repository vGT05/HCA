package Classes.Repos;

import Classes.Modelos.Usuario;
import java.sql.*;
import java.util.*;

public class RepUser {

    private Connection conexao;

    public RepUser() throws SQLException {
        conexao = Conexao.conextar();
        criarTabela();
    }

    public void criarTabela() throws SQLException {

        String query = "create table if not exists Usuarios (" +
                "Id integer primary key autoincrement , " +
                "Nome text not null, " +
                "Login text not null unique, " +
                "Senha text not null, " +
                "Perfil text not null, " +
                "Ativo integer not null default 1" +
                ")";

        PreparedStatement sql = conexao.prepareStatement(query);
        sql.execute();
        sql.close();
    }

    public void fecharConexao() throws SQLException {
        if (conexao != null && !conexao.isClosed()) {
            conexao.close();
        }
    }

    public void cadastrarUsuario(Usuario usuario) throws SQLException {

        String query = "INSERT INTO Usuarios (Nome, Login, Senha, Perfil) VALUES (?, ?, ?, ?)";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setString(1, usuario.getNome());
        sql.setString(2, usuario.getLogin());
        sql.setString(3, usuario.getSenha());
        sql.setString(4, usuario.getPerfil());

        sql.executeUpdate();
        sql.close();
    }


    public List<Usuario> listarUsuarios() throws SQLException {

        List<Usuario> lista = new ArrayList<>();

        String query = "SELECT * FROM Usuarios";

        PreparedStatement sql = conexao.prepareStatement(query);
        ResultSet resultado = sql.executeQuery();

        while (resultado.next()) {

            Usuario usuario = new Usuario(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getString("Login"),
                    resultado.getString("Senha"),
                    resultado.getString("Perfil"),
                    resultado.getBoolean("Ativo")
            );

            lista.add(usuario);
        }

        resultado.close();
        sql.close();

        return lista;
    }

    public Usuario consultarUsuarioID(int id) throws SQLException {

        String query = "SELECT * FROM Usuarios WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);
        sql.setInt(1, id);

        ResultSet resultado = sql.executeQuery();

        Usuario usuario = null;

        if (resultado.next()) {
            usuario = new Usuario(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getString("Login"),
                    resultado.getString("Senha"),
                    resultado.getString("Perfil"),
                    resultado.getBoolean("Ativo")
            );
        }

        resultado.close();
        sql.close();

        return usuario;
    }


    public boolean atualizarUsuario(Usuario usuario) throws SQLException {

        String query = "UPDATE Usuarios SET Nome = ?, Login = ?, Perfil = ? WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setString(1, usuario.getNome());
        sql.setString(2, usuario.getLogin());
        sql.setString(3, usuario.getPerfil());
        sql.setInt(4, usuario.getId());

        int linhas = sql.executeUpdate();
        sql.close();

        return linhas > 0;
    }


    public boolean alterarStatus(int id, boolean ativo) throws SQLException {

        String query = "UPDATE Usuarios SET Ativo = ? WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setBoolean(1, ativo);
        sql.setInt(2, id);

        int linhas = sql.executeUpdate();
        sql.close();

        return linhas > 0;
    }


    public boolean excluirUsuario(int id) throws SQLException {

        String query = "DELETE FROM Usuarios WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setInt(1, id);

        int linhas = sql.executeUpdate();
        sql.close();

        return linhas > 0;
    }

    public boolean alterarSenha(int id, String senha) throws SQLException {

        String query = "UPDATE Usuarios SET Senha = ? WHERE Id = ?";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setString(1, senha);
        sql.setInt(2, id);

        int linhas = sql.executeUpdate();
        sql.close();

        return linhas > 0;
    }

    public Usuario autenticarUsuario(String login, String senha) throws SQLException {

        String query = "SELECT * FROM Usuarios WHERE Login = ? AND Senha = ? AND Ativo = 1";

        PreparedStatement sql = conexao.prepareStatement(query);

        sql.setString(1, login);
        sql.setString(2, senha);

        ResultSet resultado = sql.executeQuery();

        Usuario usuario = null;

        if (resultado.next()) {
            usuario = new Usuario(
                    resultado.getInt("Id"),
                    resultado.getString("Nome"),
                    resultado.getString("Login"),
                    resultado.getString("Senha"),
                    resultado.getString("Perfil"),
                    resultado.getBoolean("Ativo")
            );
        }

        resultado.close();
        sql.close();

        return usuario;
    }
}
