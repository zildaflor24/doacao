package services;

import model.BeneficiarioIndividual;
import repository.BeneficiarioIndividualRepository;

public class BeneficiarioIndividualService {

    private final BeneficiarioIndividualRepository repository;

    public BeneficiarioIndividualService(BeneficiarioIndividualRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(BeneficiarioIndividual beneficiario) {
        repository.salvar(beneficiario);
    }
}