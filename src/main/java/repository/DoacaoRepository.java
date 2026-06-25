package repository;

import model.Doacao;
import model.FamiliaBeneficiaria;
import jakarta.data.repository.*;
import model.Doacao;
import model.FamiliaBeneficiaria;

import java.util.List;

@Repository
public interface DoacaoRepository {

    @Insert
    void salvar(Doacao doacao);

    @Find
    Doacao buscarPorId(Long id);

    @Find
    List<Doacao> listarTodas();

    @Find
    List<Doacao> buscarPorFamilia(FamiliaBeneficiaria familia);

    @Update
    void atualizar(Doacao doacao);

    @Delete
    void remover(int doacao);
}
