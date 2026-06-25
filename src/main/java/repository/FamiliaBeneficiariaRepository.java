package repository;

import model.FamiliaBeneficiaria;
import jakarta.data.repository.*;
import java.util.List;
import java.util.Optional;

@Repository
public interface FamiliaBeneficiariaRepository {

    @Insert
    void salvar(FamiliaBeneficiaria familia);

    @Find
    FamiliaBeneficiaria buscarPorId(Long idFamilia);

    @Find
    List<FamiliaBeneficiaria> listarTodas();

    @Find
    Optional<FamiliaBeneficiaria> buscarPorNomeResponsavel(String nomeResponsavel);

    @Update
    void atualizar(FamiliaBeneficiaria familia);

    @Delete
    void remover(FamiliaBeneficiaria familia);
}