package services;

import model.TreinamentoCapacitacao;
import repository.TreinamentoCapacitacaoRepository;

public class TreinamentoCapacitacaoService {

    private final TreinamentoCapacitacaoRepository repository;

    public TreinamentoCapacitacaoService(TreinamentoCapacitacaoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(TreinamentoCapacitacao treinamento) {
        repository.salvar(treinamento);
    }
}