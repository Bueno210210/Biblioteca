package controllers;

import DAO.LivroDAO;
import java.sql.SQLException;
import java.util.ArrayList;
import models.Livro;

/**
 *
 * @author pedro
 */
public class LivroController {
     private LivroDAO dao;
     
      public LivroController()
    {
        dao = new LivroDAO();
    }
    
    public void cadastrarLivro(Livro livro) throws SQLException
    {
        dao.salvar(livro);
    }
    
    public ArrayList<Livro> buscarLivro() throws SQLException
    {
        return dao.listar();
    }
    
    public void excluirLivro(int id) throws SQLException
    {
        dao.excluir(id);
    }
    
    public void atualizarLivro(Livro livro) throws SQLException
    {
        dao.atualizar(livro);
    }
    
}