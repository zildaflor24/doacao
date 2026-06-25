package repository;

import model.TreinamentoCapacitacao;
import jakarta.data.repository.*;
import java.util.List;

@Repository
public interface TreinamentoCapacitacaoRepository {

    @Insert
    void salvar(TreinamentoCapacitacao treinamento);

    @Find
    TreinamentoCapacitacao buscarPorCodigo(Long codigoTreinamento);

    @Find
    List<TreinamentoCapacitacao> listarTodos();

    @Update
    void atualizar(TreinamentoCapacitacao treinamento);

    @Delete
    void remover(TreinamentoCapacitacao treinamento);
}
