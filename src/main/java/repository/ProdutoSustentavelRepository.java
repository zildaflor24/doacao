package repository;

import model.ProdutoSustentavel;
import jakarta.data.repository.*;
import java.util.List;

@Repository
public interface ProdutoSustentavelRepository {

    @Insert
    void salvar(ProdutoSustentavel produto);

    @Find
    ProdutoSustentavel buscarPorCodigo(Long codigoProduto);

    @Find
    List<ProdutoSustentavel> listarTodos();

    @Update
    void atualizar(ProdutoSustentavel produto);

    @Delete
    void remover(ProdutoSustentavel produto);
}