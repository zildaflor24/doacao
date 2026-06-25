package services;

import model.AcessoSistema;
import repository.AcessoSistemaRepository;

public class AcessoSistemaService {

    private final AcessoSistemaRepository repository;

    public AcessoSistemaService(AcessoSistemaRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(AcessoSistema acesso) {
        repository.salvar(acesso);
    }

    public void listarTodos() {
        repository.listarTodos();
    }

    public void atualizar(AcessoSistema acesso) {
        repository.atualizar(acesso);
    }

    public void remover(AcessoSistema acesso) {
        repository.remover(acesso);
    }
}