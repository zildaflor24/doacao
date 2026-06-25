package services;

import model.ProdutoSustentavel;
import repository.ProdutoSustentavelRepository;

public class ProdutoSustentavelService {

    private final ProdutoSustentavelRepository repository;

    public ProdutoSustentavelService(ProdutoSustentavelRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(ProdutoSustentavel produto) {
        repository.salvar(produto);
    }
}