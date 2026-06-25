package services;

import model.FamiliaBeneficiaria;
import repository.FamiliaBeneficiariaRepository;

public class FamiliaBeneficiariaService {

    private final FamiliaBeneficiariaRepository repository;

    public FamiliaBeneficiariaService(FamiliaBeneficiariaRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(FamiliaBeneficiaria familia) {
        repository.salvar(familia);
    }
}
