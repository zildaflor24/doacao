package services;

import model.ProdutorParceiro;
import repository.ProdutorParceiroRepository;

public class ProdutorParceiroService {

    private final ProdutorParceiroRepository repository;

    public ProdutorParceiroService(ProdutorParceiroRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(ProdutorParceiro produtor) {
        repository.salvar(produtor);
    }
}
