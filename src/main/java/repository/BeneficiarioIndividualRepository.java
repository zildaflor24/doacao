package repository;

import jakarta.data.repository.*;
import model.BeneficiarioIndividual;

import java.util.List;

@Repository
public interface BeneficiarioIndividualRepository {

    @Insert
    void salvar(BeneficiarioIndividual beneficiario);

    @Find
    BeneficiarioIndividual buscarPorCpf(String cpf);

    @Find
    List<BeneficiarioIndividual> listarTodos();

    @Update
    void atualizar(BeneficiarioIndividual beneficiario);

    @Delete
    void remover(BeneficiarioIndividual beneficiario);
}
