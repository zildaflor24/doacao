package repository;

import model.ProdutorParceiro;
import jakarta.data.repository.*;
import java.util.List;

@Repository
public interface ProdutorParceiroRepository {

    @Insert
    void salvar(ProdutorParceiro produtor);

    @Find
    ProdutorParceiro buscarPorCnpj(String cnpj);

    @Find
    List<ProdutorParceiro> listarTodos();

    @Find
    List<ProdutorParceiro> buscarPorSeloSustentabilidade(boolean possuiSelo);

    @Update
    void atualizar(ProdutorParceiro produtor);

    @Delete
    void remover(ProdutorParceiro produtor);
}
