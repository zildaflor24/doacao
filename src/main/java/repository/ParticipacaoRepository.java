package repository;


import jakarta.data.repository.*;
import model.BeneficiarioIndividual;
import model.Participacao;

import java.util.List;

@Repository
public interface ParticipacaoRepository {

    @Insert
    void salvar(Participacao participacao);

    @Find
    Participacao buscarPorId(Long id);

    @Find
    List<Participacao> listarTodas();

    @Find
    List<Participacao> buscarPorBeneficiario(BeneficiarioIndividual beneficiario);

    @Update
    void atualizar(Participacao participacao);

    @Delete
    void remover(Participacao participacao);

}