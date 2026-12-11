package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import models.Livro;

/**
 *
 * @author pedro
 */
public class LivroDAO {
    
    public void salvar(Livro livro) throws SQLException {
        String sql = "INSERT INTO livros (titulo, autor, lancamento, paginas) VALUES (?, ?, ?, ?)";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setDate(3, java.sql.Date.valueOf(livro.getLancamento()));
            stmt.setInt(4, livro.getPaginas());

            stmt.executeUpdate();
        }
    }

    public ArrayList<Livro> listar() throws SQLException {
        ArrayList<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                LocalDate lancamento = rs.getDate("lancamento").toLocalDate();
                int paginas = rs.getInt("paginas");

                Livro livro = new Livro(titulo, autor, lancamento, paginas);
                livro.setId(id);
                
                livros.add(livro);
            }
        }
        
        return livros;
    }
    
    public void atualizar(Livro livro) throws SQLException {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, lancamento = ?, paginas = ? WHERE id = ?";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setDate(3, java.sql.Date.valueOf(livro.getLancamento()));
            stmt.setInt(4, livro.getPaginas());
            stmt.setInt(5, livro.getId());

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM livros WHERE id = ?";

        try (Connection conexao = DbConnection.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
