package services;

import model.Participacao;
import repository.ParticipacaoRepository;

public class ParticipacaoService {

    private final ParticipacaoRepository repository;

    public ParticipacaoService(ParticipacaoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Participacao participacao) {
        repository.salvar(participacao);
    }
}