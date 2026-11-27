package ex03;

import java.sql.SQLException;
import java.util.List;

public class ProdutoService {

    private final ProdutoDAO dao = new ProdutoDAO();

    public List<Produto> listar() throws SQLException {
        return dao.listar();
    }

    public void inserir(String nome, double preco) throws SQLException {
        validar(nome, preco);
        dao.inserir(new Produto(0, nome.trim(), preco));
    }

    public boolean atualizar(int id, String nome, double preco) throws SQLException {
        validarId(id);
        validar(nome, preco);
        return dao.atualizar(new Produto(id, nome.trim(), preco));
    }

    public boolean excluir(int id) throws SQLException {
        validarId(id);
        return dao.excluir(id);
    }

    private void validar(String nome, double preco) {
        if (nome == null || nome.isBlank() || nome.trim().length() > 100
                || !Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Nome ou preco invalido.");
        }
    }

    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalido.");
        }
    }
}
