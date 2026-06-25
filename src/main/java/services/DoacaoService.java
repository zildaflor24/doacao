package services;

import model.Doacao;
import repository.DoacaoRepository;

public class DoacaoService {

    private final DoacaoRepository repository;
    public DoacaoService(DoacaoRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Doacao doacao) {

        try {
            repository.salvar(doacao);
            System.out.println("Doação cadastrada com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao cadastrar doação.");
        }
    }

    public void listarDoacoes() {

        try {
            repository.listarTodas()
                    .forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Erro ao listar doações.");
        }
    }

    public void excluirDoacao(int idDoacao) {

        try {
            repository.remover(idDoacao);
            System.out.println("Doação removida com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao remover doação.");
        }
    }
}
