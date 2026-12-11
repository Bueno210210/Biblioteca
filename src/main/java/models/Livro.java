package models;

import java.time.LocalDate;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private LocalDate lancamento;
    private int paginas;

    public Livro(String titulo, String autor, LocalDate lancamento, int paginas) {
        setTitulo(titulo);
        setAutor(autor);
        setLancamento(lancamento);
        setPaginas(paginas);
    }

    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Por favor informe o título do livro");
        }
        if (titulo.trim().length() < 3) {
            throw new IllegalArgumentException("O título do livro deve conter pelo menos 3 caracteres.");
        }
    }
    
    private void validarAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Por favor informe o nome do autor do livro");
        }
    }
    
    private void validarLancamento(LocalDate lancamento) {
        if (lancamento == null) {
            throw new IllegalArgumentException("Por favor informe a data de lançamento");
        }
        if (lancamento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de lançamento não pode ser futura");
        }
    }
    
    private void validarPaginas(int paginas) {
        if (paginas <= 0) {
            throw new IllegalArgumentException("O livro precisa ter ao menos 1 página");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        validarTitulo(titulo);
        this.titulo = titulo.trim();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        validarAutor(autor);
        this.autor = autor.trim();
    }

    public LocalDate getLancamento() {
        return lancamento;
    }

    public void setLancamento(LocalDate lancamento) {
        validarLancamento(lancamento);
        this.lancamento = lancamento;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        validarPaginas(paginas);
        this.paginas = paginas;
    }
}
